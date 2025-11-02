package exercice6;

import graphicLayer.GElement;
import stree.parser.SNode;

import java.awt.*;

/**
 * Classe Translate
 * -----------------
 * Commande permettant de déplacer un élément graphique à l’écran
 * en appliquant un vecteur de translation (dx, dy).
 *
 * Dépendances :
 * - GElement : élément graphique pouvant être déplacé.
 * - SNode : structure représentant la commande scriptée.
 * - Point : représente le vecteur de déplacement.
 */
public class Translate implements Command {

	/**
	 * Méthode run
	 * ------------
	 * Interprète une commande `(obj translate dx dy)` et applique
	 * un déplacement à l’élément graphique ciblé.
	 *
	 * @param receiver Référence vers l’objet graphique à déplacer.
	 * @param method S-expression contenant :
	 *        - en position 2 : le déplacement horizontal (dx),
	 *        - en position 3 : le déplacement vertical (dy).
	 * @return La même référence après translation.
	 *
	 * Algorithme :
	 * 1. Extraire dx et dy depuis la commande.
	 * 2. Créer un vecteur Point(dx, dy).
	 * 3. Appliquer translate() sur l’élément.
	 */
	@Override
	public Reference run(Reference receiver, SNode method) {
		int dx = Integer.parseInt(method.get(2).contents());
		int dy = Integer.parseInt(method.get(3).contents());

		GElement element = (GElement) receiver.getReceiver();
		Point p = new Point(dx, dy);
		element.translate(p);

		return receiver;
	}
}
