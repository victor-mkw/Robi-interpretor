package exercice6;

import graphicLayer.GElement;
import graphicLayer.GSpace;
import stree.parser.SNode;
import tools.Tools;

import java.awt.*;

/**
 * Classe SetColor
 * ----------------
 * Commande permettant de modifier la couleur d’un objet graphique.
 * Cette commande peut être appliquée :
 * - à un élément graphique (ex : GRect, GOval) pour modifier sa couleur de remplissage,
 * - à une scène (`GSpace`) pour changer sa couleur de fond.
 *
 * Dépendances :
 * - GElement : pour les objets graphiques colorables.
 * - GSpace : pour les fenêtres (fond).
 * - Tools : utilitaire convertissant un nom de couleur en objet `Color`.
 */
public class SetColor implements Command {

    /**
     * Méthode run
     * -----------
     * Applique une couleur à l’objet cible (élément ou scène).
     *
     * @param receiver Référence vers l’objet à colorer (GElement ou GSpace).
     * @param method S-expression contenant le nom de la couleur à appliquer (en position 2).
     * @return La même référence après modification.
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        // Récupération de la couleur à partir de son nom
        Color c = Tools.getColorByName(method.get(2).contents());

        // Objet réel à modifier
        Object receiverObj = receiver.getReceiver();

        // Application de la couleur selon le type de l’objet
        if (receiverObj instanceof GElement) {
            ((GElement) receiverObj).setColor(c);
        } else if (receiverObj instanceof GSpace) {
            ((GSpace) receiverObj).setBackground(c);
        }

        return receiver;
    }
}
