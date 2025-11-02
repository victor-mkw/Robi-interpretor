package exercice4_2;

import exercice4.Command;
import exercice4.Reference;
import graphicLayer.GElement;
import stree.parser.SNode;
import tools.Tools;

import java.awt.*;

/**
 * Classe SetColor
 * ---------------
 * Commande permettant de modifier la couleur d’un élément graphique (GElement).
 *
 * Dépendances :
 * - Tools.getColorByName : convertit une chaîne (ex: "red") en objet Color.
 * - GElement : élément graphique possédant une méthode setColor.
 */
public class SetColor implements Command {

    /**
     * Modifie la couleur de l’élément graphique cible.
     *
     * @param receiver Reference contenant l'objet graphique (GElement).
     * @param method S-expression dont le 3e élément est le nom de la couleur.
     * @return La même référence après modification.
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        Color c = Tools.getColorByName(method.get(2).contents());
        ((GElement) receiver.getReceiver()).setColor(c);
        return receiver;
    }
}
