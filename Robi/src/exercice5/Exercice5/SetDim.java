package exercice5.Exercice5;

import graphicLayer.GBounded;
import graphicLayer.GSpace;
import stree.parser.SNode;

import java.awt.*;

/**
 * Classe SetDim
 * --------------
 * Commande permettant de modifier les dimensions d’un élément graphique.
 * Elle peut s’appliquer à :
 * - un élément graphique classique (implémentant GBounded),
 * - ou à une scène principale (GSpace).
 *
 * Dépendances :
 * - GBounded : interface des objets graphiques ayant une taille (ex : GRect, GOval...).
 * - GSpace : fenêtre graphique principale.
 * - SNode : structure contenant l’expression S-expression à interpréter.
 */
public class SetDim implements Command {

	/**
	 * Méthode run
	 * -----------
	 * Définit une nouvelle dimension (largeur, hauteur) pour l’objet ciblé.
	 *
	 * @param receiver référence de l’objet à redimensionner.
	 * @param method S-expression contenant les dimensions en 3e et 4e positions.
	 * @return la même référence (receiver) après modification.
	 */
	@Override
	public Reference run(Reference receiver, SNode method) {
		int width = Integer.parseInt(method.get(2).contents());
        int height = Integer.parseInt(method.get(3).contents());

        Object receiverObj = receiver.getReceiver();

        // Si c’est un objet graphique classique
        if (receiverObj instanceof GBounded) {
            GBounded element = (GBounded) receiverObj;
            Dimension dim = new Dimension(width, height);
            element.setDimension(dim);

        // Si c’est la fenêtre principale
        } else if (receiverObj instanceof GSpace) {
            GSpace element = (GSpace) receiverObj;
            Dimension d = new Dimension(width, height);
            element.changeWindowSize(d);

        // Cas d'erreur : type non reconnu
        } else {
            System.err.println("Erreur avec le type de l'objet");
        }

        return receiver;
	}
}
