package exercice6;

import graphicLayer.GBounded;
import graphicLayer.GSpace;
import stree.parser.SNode;

import java.awt.*;

/**
 * Classe SetDim
 * ----------------
 * Commande permettant de définir les dimensions (largeur, hauteur)
 * d’un objet graphique ou d’une scène.
 *
 * Cette commande s’applique :
 * - aux objets graphiques de type GBounded (comme GRect, GOval),
 * - à la scène principale (GSpace) pour changer sa taille.
 *
 * Dépendances :
 * - GBounded : interface des objets ayant une taille modifiable.
 * - GSpace : fenêtre principale.
 * - Dimension : structure pour stocker largeur et hauteur.
 */
public class SetDim implements Command {

	/**
	 * Méthode run
	 * -----------
	 * Applique une nouvelle dimension à l’objet spécifié.
	 *
	 * @param receiver Référence vers l’objet cible (GElement ou GSpace).
	 * @param method S-expression contenant la largeur (position 2) et la hauteur (position 3).
	 * @return La même référence après modification.
	 *
	 * Algorithme :
	 * 1. Convertir les arguments en entiers (width, height).
	 * 2. Si l’objet est un GBounded → appel à setDimension().
	 * 3. Si l’objet est un GSpace → appel à changeWindowSize().
	 * 4. Sinon → message d’erreur.
	 */
	@Override
	public Reference run(Reference receiver, SNode method) {
		int width = Integer.parseInt(method.get(2).contents());
		int height = Integer.parseInt(method.get(3).contents());

		Object receiverObj = receiver.getReceiver();

		if (receiverObj instanceof GBounded) {
			GBounded element = (GBounded) receiverObj;
			Dimension dim = new Dimension(width, height);
			element.setDimension(dim);
		} else if (receiverObj instanceof GSpace) {
			GSpace element = (GSpace) receiverObj;
			Dimension d = new Dimension(width, height);
			element.changeWindowSize(d);
		} else {
			System.err.println("Erreur avec le type de l'objet");
		}

		return receiver;
	}
}
