package exercice5.Exercice5;

import graphicLayer.GElement;
import stree.parser.SNode;

import java.lang.reflect.InvocationTargetException;

/**
 * Classe NewElement
 * ------------------
 * Cette commande permet de créer dynamiquement un nouvel élément graphique (ex : GRect, GOval),
 * à partir d'une référence de classe (Class<GElement>) fournie dans le script.
 * Elle est utilisée dans des expressions de type : (space add obj (GRect new))
 *
 * Dépendances :
 * - GElement : classe de base des éléments graphiques.
 * - Environment : pour transmettre l’environnement aux nouvelles références créées.
 * - Command : pour associer dynamiquement des commandes à l’objet créé.
 * - SNode : structure représentant la commande reçue.
 *
 * Variables d’instance :
 * - environment : environnement global qui permettra d’attacher les commandes add/del
 *   aux objets nouvellement créés.
 */
public class NewElement implements Command {
	Environment environment;

	/**
	 * Constructeur
	 * @param environment environnement à associer aux objets créés.
	 */
	NewElement(Environment environment) {
		this.environment = environment;
	}

	/**
	 * Méthode run
	 * -----------
	 * Instancie dynamiquement une nouvelle classe graphique (comme GRect),
	 * puis crée une référence pour cette instance avec ses commandes associées.
	 *
	 * @param receiver référence vers une classe (ex : GRect.class).
	 * @param method S-expression décrivant la commande (ex : (GRect new)).
	 * @return une nouvelle référence associée à l’objet créé, ou null en cas d’erreur.
	 */
	@Override
	public Reference run(Reference receiver, SNode method) {
		try {
			@SuppressWarnings("unchecked")
			GElement e = ((Class<GElement>) receiver.getReceiver()).getDeclaredConstructor().newInstance();

			Reference ref = new Reference(e);

			// Commandes de base toujours disponibles
			ref.addCommand("setColor", new SetColor());
			ref.addCommand("translate", new Translate());
			ref.addCommand("setDim", new SetDim());

			// Commandes avancées pour conteneurs
			ref.addCommand("add", new AddElement(environment));
			ref.addCommand("del", new DelElement(environment));

			return ref;

		} catch (NoSuchMethodException | InvocationTargetException | InstantiationException | SecurityException e) {
			e.printStackTrace();
		} catch (IllegalAccessException | IllegalArgumentException e1) {
			e1.printStackTrace();
		} 
		return null;
	}
}
