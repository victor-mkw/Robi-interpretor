package exercice5.Exercice5;

import stree.parser.SNode;

/**
 * Interface Command :
 * -------------------
 * Interface pour appliquer le pattern Command. 
 * Chaque commande (setColor, translate, etc.) doit l’implémenter.
 * 
 * Méthode :
 * - run : exécute la commande sur un objet cible encapsulé dans une Reference.
 */
public interface Command {
	public Reference run(Reference receiver, SNode method);
}
