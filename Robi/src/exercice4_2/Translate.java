package exercice4_2;

import exercice4.Command;
import exercice4.Reference;
import graphicLayer.GElement;
import stree.parser.SNode;

import java.awt.*;

/**
 * Classe Translate
 * ----------------
 * Commande permettant de déplacer un élément graphique (GElement) d’un certain décalage.
 *
 * Dépendances :
 * - GElement : élément graphique pouvant être déplacé via translate(Point).
 * - Point : représente un décalage en x et y.
 */
public class Translate implements Command {

    /**
     * Déplace l’élément graphique de (dx, dy) par rapport à sa position actuelle.
     *
     * @param receiver Reference contenant un GElement.
     * @param method S-expression dont les 3e et 4e éléments sont les décalages en x et y.
     * @return La même référence après translation.
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        int dx = Integer.parseInt(method.get(2).contents());
        int dy = Integer.parseInt(method.get(3).contents());

        GElement element = (GElement) receiver.getReceiver();
        element.translate(new Point(dx, dy));

        return receiver;
    }
}
