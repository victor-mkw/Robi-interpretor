package exercice4_2;

import stree.parser.SNode;

/**
 * Interface Command
 * -----------------
 * Représente une action exécutable dans le système.
 * Chaque commande doit définir la méthode run, qui applique une opération
 * à un receiver (Reference) à partir d’une S-expression (SNode).
 *
 * Dépendances :
 * - Reference : objet cible de la commande.
 * - SNode : représentation de l’appel sous forme d’arbre syntaxique.
 */
public interface Command {
    
    /**
     * Exécute la commande sur le receiver en analysant la S-expression.
     *
     * @param receiver Objet cible sur lequel la commande agit.
     * @param method SNode représentant l’appel (ex : ("translate" "obj" 10 20)).
     * @return Une Reference, souvent le receiver lui-même après modification.
     */
    public Reference run(Reference receiver, SNode method);
}
