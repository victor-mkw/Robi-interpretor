package exercice5.Exercice5;

import graphicLayer.GElement;
import stree.parser.SNode;

import java.awt.*;

/**
 * Classe Translate
 * -----------------
 * Commande permettant de déplacer un élément graphique à l’écran 
 * selon un vecteur de translation (dx, dy).
 * Utilisable dans une S-expression de type :
 * (robi translate 50 30)
 *
 * Dépendances :
 * - GElement : élément graphique pouvant être déplacé.
 * - SNode : commande représentée sous forme de S-expression.
 */
public class Translate implements Command {

	/**
	 * Méthode run
	 * -----------
	 * Applique une translation à l’objet graphique ciblé.
	 *
	 * @param receiver référence vers l’élément graphique à déplacer.
	 * @param method S-expression contenant les décalages dx et dy (en 3e et 4e position).
	 * @return la même référence après application de la translation.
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
