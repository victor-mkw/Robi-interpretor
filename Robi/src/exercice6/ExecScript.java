package exercice6;

import stree.parser.SNode;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * Classe ExecScript
 * ------------------
 * Représente une commande scriptée contenant une liste d'instructions à exécuter.
 * Elle permet de définir des scripts réutilisables avec des paramètres, via des S-expressions.
 *
 * Ce mécanisme permet notamment de simuler des macros ou fonctions avec des paramètres.
 *
 * Dépendances :
 * - SNode : représente les lignes de script en S-expression.
 * - Reference : pour exécuter les commandes dynamiquement sur les objets référencés.
 * - Environment : pour accéder aux références existantes pendant le script.
 *
 * Variables d’instance :
 * - listeExec : liste des lignes de script à exécuter.
 * - attributs : table des arguments passés au script, liés à des noms (comme "self").
 * - root : environnement global utilisé pour résoudre les références pendant l'exécution.
 */
public class ExecScript implements Command {

    List<SNode> listeExec;
    Map<String, String> attributs = new HashMap<>();
    Environment root;

    /**
     * Constructeur
     * @param script Liste des instructions à exécuter (une ou plusieurs S-expressions).
     * @param environment Environnement dans lequel seront recherchées les références.
     */
    public ExecScript(List<SNode> script, Environment environment) {
        this.listeExec = script;
        attributs.put("self", "self");
        this.root = environment;
    }

    /**
     * Méthode run
     * -----------
     * Exécute le script en remplaçant dynamiquement les attributs dans chaque ligne.
     * Chaque ligne est ensuite exécutée sur l’objet concerné, selon son nom ou référence.
     *
     * @param receiver Référence principale sur laquelle appliquer le script.
     * @param method S-expression contenant les valeurs des paramètres à substituer.
     * @return La dernière référence exécutée dans le script.
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        // 1 - Remplissage de la table d’attributs à partir des arguments
        Iterator<SNode> itor = listeExec.iterator();
        SNode next = itor.next();
        for (int i = 1; i < next.size(); i++) {
            attributs.put(next.get(i).contents(), method.get(i + 1).contents());
        }

        // 2 - Exécution ligne par ligne du script
        Reference result = receiver;
        while (itor.hasNext()) {
            next = itor.next();

            // Substitution des attributs (paramètres) dans chaque expression
            for (int i = 0; i < next.size(); i++) {
                if (attributs.containsKey(next.get(i).contents())) {
                    next.get(i).setContents(attributs.get(next.get(i).contents()));
                }
            }

            // Cas : appel d'une méthode sur une sous-référence (ex: self.nom)
            if (next.size() > 0 && next.get(0).contents().contains(".")) {
                String[] parts = next.get(0).contents().split("\\.");
                if (parts.length == 2) {
                    Reference target = root.getReferenceByName(attributs.get(parts[1]));
                    if (target != null) {
                        result = target.run(next);
                    }
                }
            } else {
                // Appel direct sur la référence principale
                result = receiver.run(next);
            }
        }
        return result;
    }
}
