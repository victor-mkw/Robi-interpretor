package exercice4_2;

import exercice4.Command;
import exercice4.Reference;
import graphicLayer.GString;
import stree.parser.SNode;

/**
 * Classe NewString
 * ----------------
 * Cette commande crée un objet texte (GString) à partir d’une chaîne donnée,
 * l’encapsule dans une Reference, et lui associe des commandes manipulables.
 *
 * Dépendances :
 * - GString : composant graphique représentant un texte.
 * - Reference : enveloppe contenant l’objet et ses commandes.
 * - SetColor, Translate : commandes pour modifier l’apparence et la position du texte.
 */
public class NewString implements Command {

    /**
     * Crée un GString à partir du texte fourni, puis l'encapsule dans une Reference.
     * 
     * @param receiver Ignoré ici.
     * @param method Expression contenant le texte (3e élément).
     * @return Une Reference avec le GString et les commandes "setColor" et "translate".
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        String text = method.get(2).contents();             // Récupère le texte
        GString gString = new GString(text);                // Crée le GString
        Reference ref = new Reference(gString);             // Crée la Reference
        ref.addCommand("setColor", new SetColor());         // Ajoute commande couleur
        ref.addCommand("translate", new Translate());       // Ajoute commande déplacement
        return ref;
    }
}
