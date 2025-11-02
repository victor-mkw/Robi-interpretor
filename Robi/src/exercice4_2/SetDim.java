package exercice4_2;

import exercice4.Command;
import exercice4.Reference;
import graphicLayer.GBounded;
import stree.parser.SNode;

import java.awt.*;

/**
 * Classe SetDim
 * -------------
 * Commande permettant de modifier les dimensions d’un objet graphique de type GBounded.
 *
 * Dépendances :
 * - GBounded : interface ou classe représentant un élément ayant une largeur et une hauteur.
 * - Dimension : objet AWT représentant les dimensions (largeur, hauteur).
 */
public class SetDim implements Command {

    /**
     * Modifie les dimensions (largeur et hauteur) de l’objet GBounded ciblé.
     *
     * @param receiver Reference contenant l’objet graphique.
     * @param method S-expression dont le 3e et 4e éléments sont les dimensions à appliquer.
     * @return La même référence, après modification des dimensions.
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        int width = Integer.parseInt(method.get(2).contents());
        int height = Integer.parseInt(method.get(3).contents());

        Object receiverObj = receiver.getReceiver();

        if (receiverObj instanceof GBounded) {
            GBounded element = (GBounded) receiverObj;
            element.setDimension(new Dimension(width, height));
        } else {
            System.err.println("Erreur avec le type de l'objet"); // Sécurité : l’objet doit être GBounded
        }

        return receiver;
    }
}
