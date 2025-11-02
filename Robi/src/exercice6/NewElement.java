package exercice6;

import graphicLayer.GElement;
import stree.parser.SNode;

/**
 * Classe NewElement
 * -------------------
 * Commande permettant d’instancier dynamiquement un élément graphique (GElement)
 * à partir d’une référence de classe. Elle est utilisée dans des scripts de type :
 * (space add obj (Rect new))
 *
 * Dépendances :
 * - GElement : classe mère de tous les objets graphiques.
 * - Reference : pour encapsuler l’objet nouvellement créé.
 * - Command : pour lier dynamiquement des comportements à cet objet.
 * - Script, AddElement, DelElement : commandes associées à l’objet créé.
 */
public class NewElement implements Command {

	/**
	 * Méthode run
	 * -----------
	 * Instancie un nouvel objet graphique via une classe contenue dans `receiver`,
	 * crée une `Reference` associée à cet objet, et lui ajoute les commandes de base.
	 *
	 * @param receiver Référence vers une classe Java (ex : GRect.class, GOval.class).
	 * @param method S-expression contenant la commande "new".
	 * @return Une nouvelle `Reference` avec commandes, ou null en cas d’erreur.
	 *
	 * Remarque :
	 * - L’environnement n’est pas initialisé ici, il le sera plus tard par AddElement.
	 */
	@Override
	public Reference run(Reference receiver, SNode method) {
		try {
			@SuppressWarnings("unchecked")
			GElement e = ((Class<GElement>) receiver.getReceiver()).getDeclaredConstructor().newInstance();

			Reference ref = new Reference(e);

			// Ajout des commandes disponibles pour ce nouvel objet
			ref.addCommand("setColor", new SetColor());
			ref.addCommand("translate", new Translate());
			ref.addCommand("setDim", new SetDim());
			ref.addCommand("addScript", new Script(receiver.getEnvironment()));
			ref.addCommand("add", new AddElement());
			ref.addCommand("del", new DelElement());

			return ref;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
