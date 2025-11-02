package exercice5.Exercice5;

import graphicLayer.GString;
import stree.parser.SNode;

/**
 * Classe NewString
 * ------------------
 * Commande permettant de créer un objet `GString`, c’est-à-dire une étiquette de texte
 * affichable à l’écran.
 * Utilisable dans une S-expression de type :
 * (space add label (Label new "Bonjour"))
 *
 * Dépendances :
 * - GString : classe graphique pour afficher du texte.
 * - Command : interface des commandes.
 * - SNode : structure représentant la commande avec ses arguments.
 */
public class NewString implements Command {

	/**
	 * Méthode run
	 * -----------
	 * Crée un objet texte à partir d’un contenu donné dans la S-expression,
	 * et retourne une `Reference` enrichie avec des commandes de base.
	 *
	 * @param receiver non utilisé ici (le type de texte est toujours GString).
	 * @param method S-expression contenant le texte à afficher (en 3e position).
	 * @return une référence vers le nouvel objet GString.
	 */
	@Override
	public Reference run(Reference receiver, SNode method) {
		String text = method.get(2).contents();         // Texte fourni dans la commande

		GString gString = new GString(text);            // Création de l’objet graphique

		Reference ref = new Reference(gString);         // Encapsulation dans une Reference

		ref.addCommand("setColor", new SetColor());     // Commande pour changer la couleur
		ref.addCommand("translate", new Translate());   // Commande pour le positionner

		return ref;
	}
}
