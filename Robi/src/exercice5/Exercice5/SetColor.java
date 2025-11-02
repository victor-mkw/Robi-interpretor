package exercice5.Exercice5;

import graphicLayer.GElement;
import graphicLayer.GSpace;
import stree.parser.SNode;
import tools.Tools;

import java.awt.*;

/**
 * Classe SetColor
 * ----------------
 * Commande qui permet de modifier la couleur d’un objet graphique.
 * Elle peut s’appliquer aussi bien à un élément (ex : GRect, GOval) qu’à la scène (GSpace).
 *
 * Dépendances :
 * - GElement : interface commune des éléments graphiques pouvant être colorés.
 * - GSpace : fenêtre principale, dont on peut changer l’arrière-plan.
 * - Tools : utilitaire pour convertir une chaîne en couleur (ex : "red" → Color.RED).
 * - SNode : structure représentant la commande S-expression.
 */
public class SetColor implements Command {

    /**
     * Méthode run
     * -----------
     * Applique une couleur à l’objet cible de la commande, que ce soit un élément graphique ou la scène.
     *
     * @param receiver référence vers l’objet à colorer (GElement ou GSpace).
     * @param method S-expression contenant le nom de la couleur (en 3e position).
     * @return la référence du receiver après modification (pour enchaînements éventuels).
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        // Récupération de la couleur via un nom (ex : "blue", "yellow")
        Color c = Tools.getColorByName(method.get(2).contents());
        Object receiverObj = receiver.getReceiver();

        // Application de la couleur selon le type d’objet
        if (receiverObj instanceof GElement) {
            ((GElement) receiverObj).setColor(c);
        } else if (receiverObj instanceof GSpace) {
            ((GSpace) receiverObj).setBackground(c);
        }

        return receiver;
    }
}
