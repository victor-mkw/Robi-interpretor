package exercice6;

import graphicLayer.GString;
import stree.parser.SNode;

/**
 * Classe NewString
 * ------------------
 * Commande permettant de créer dynamiquement un objet graphique de type `GString`,
 * c’est-à-dire une étiquette de texte affichable à l’écran.
 * Utilisable dans une S-expression comme :
 * (space add hello (Label new "Hello world"))
 *
 * Dépendances :
 * - GString : classe graphique pour l’affichage de texte.
 * - Reference : encapsule l’objet graphique et ses commandes.
 * - SetColor, Translate : commandes associables au texte.
 */
public class NewString implements Command {

	/**
	 * Méthode run
	 * -----------
	 * Instancie un objet `GString` avec le texte donné, l’encapsule dans une `Reference`,
	 * puis y associe les commandes de base (setColor, translate).
	 *
	 * @param receiver non utilisé ici (le type est toujours GString).
	 * @param method S-expression contenant le texte à afficher (en 3e position).
	 * @return une référence vers l’objet texte nouvellement créé.
	 */
	@Override
	public Reference run(Reference receiver, SNode method) {
		String text = method.get(2).contents(); // Récupère le texte depuis la S-expression

		GString gString = new GString(text);    // Création de l’étiquette

		Reference ref = new Reference(gString); // Encapsulation

		// Commandes disponibles sur ce texte
		ref.addCommand("setColor", new SetColor());
		ref.addCommand("translate", new Translate());

		return ref;
	}
}
