package exercice6;

import stree.parser.SNode;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Script
 * ----------------
 * Commande permettant à un utilisateur de **définir dynamiquement un script** nommé,
 * qui pourra ensuite être exécuté comme une commande.
 * Elle agit comme un "enregistreur" de fonctions personnalisées.
 *
 * Dépendances :
 * - Environment : utilisé pour résoudre les références lors de l'exécution du script.
 * - ExecScript : représente une instance exécutable d’un script.
 * - SNode : structure représentant les instructions du script en S-expression.
 */
public class Script implements Command {

    // Environnement global à utiliser si le receiver n’en possède pas
    private Environment environment;

    /** Constructeur : stocke l’environnement de référence pour exécuter les scripts */
    public Script(Environment environment) {
        this.environment = environment;
    }

    /**
     * Méthode run
     * -----------
     * Crée dynamiquement une nouvelle commande (script utilisateur) et l’ajoute
     * à la table des commandes du `receiver`.
     *
     * @param receiver L'objet sur lequel on ajoute une nouvelle commande scriptée.
     * @param method S-expression contenant :
     *        - le nom du script (en position 2),
     *        - le corps du script (en position 3).
     *
     * @return le `receiver` enrichi de la commande scriptée.
     *
     * Algorithme :
     * 1. Récupère le nom du script et son contenu (liste d’instructions).
     * 2. Crée une commande anonyme (`Command`) qui exécutera ce script.
     * 3. Cette commande instancie un `ExecScript` et le lance.
     * 4. Lie cette nouvelle commande au `receiver`.
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        try {
            String scriptName = method.get(2).contents();      // Nom du script à ajouter
            SNode scriptNode = method.get(3);                  // Corps du script

            if (scriptNode == null) {
                throw new RuntimeException("Script body cannot be null");
            }

            // Création d’une commande scriptée anonyme
            Command cmd = new Command() {
                @Override
                public Reference run(Reference receiver, SNode callMethod) {
                    // Étape 1 : créer une liste indépendante des instructions
                    List<SNode> scriptInstructions = new ArrayList<>();
                    for (int i = 0; i < scriptNode.size(); i++) {
                        scriptInstructions.add(scriptNode.get(i));
                    }

                    // Étape 2 : déterminer l’environnement d’exécution
                    Environment currentEnv = receiver.getEnvironment();
                    if (currentEnv == null) {
                        currentEnv = environment;
                    }

                    // Étape 3 : exécuter le script dans cet environnement
                    ExecScript execScript = new ExecScript(scriptInstructions, currentEnv);
                    return execScript.run(receiver, callMethod);
                }
            };

            // Ajout du script comme commande nommée
            receiver.addCommand(scriptName, cmd);
            return receiver;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
