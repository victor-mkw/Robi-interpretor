package exercice4_2;

import exercice4.Environment;
import exercice4.Reference;
import stree.parser.SNode;

/**
 * Classe Interpreter
 * ------------------
 * Permet d'exécuter dynamiquement une instruction exprimée en S-expression,
 * en récupérant le receiver depuis l’environnement et en lançant la commande correspondante.
 *
 * Dépendances :
 * - Environment : pour accéder aux références nommées des objets.
 * - SNode : représente une commande sous forme d’arbre syntaxique.
 * - Reference : contient l’objet ciblé et ses commandes.
 */
public class Interpreter {

    /**
     * Exécute une commande sur le receiver désigné dans la S-expression.
     *
     * @param environment Environnement contenant les références nommées.
     * @param next S-expression de la forme ("receiver" "commande" ...).
     */
    public void compute(Environment environment, SNode next) {
        String receiverName = next.get(0).contents();                      // Nom de l’objet (ex: "space", "robi")
        Reference receiver = environment.getReferenceByName(receiverName); // Récupère la référence correspondante
        receiver.run(next);                                               // Exécute la commande
    }
}
