package exercice6;

import graphicLayer.GContainer;
import graphicLayer.GElement;
import stree.parser.SNode;

/**
 * Classe AddElement
 * ------------------
 * Commande permettant d'ajouter dynamiquement un nouvel élément graphique à un conteneur (ex : GSpace),
 * en l'instanciant via une S-expression et en l'enregistrant dans l’environnement.
 *
 * Exemple d’utilisation :
 * (space add monRect (Rect new))
 *
 * Dépendances :
 * - GContainer : conteneur graphique qui reçoit l’élément.
 * - GElement : élément graphique ajouté à la scène.
 * - Environment : structure de gestion des références nommées.
 * - Reference : encapsule l'objet créé et ses commandes.
 * - SNode : contient la commande complète (objet, action, nom, constructeur...).
 */
public class AddElement implements Command {

	/**
	 * Méthode run
	 * -----------
	 * Crée un élément via une commande de type `(Classe new ...)` et l’ajoute dans un conteneur.
	 * Enregistre également l’élément dans l’environnement sous un nom fourni.
	 *
	 * @param receiver Référence vers le conteneur (ex: GSpace) qui recevra le nouvel élément.
	 * @param method S-expression contenant :
	 *               - le nom de l’élément à créer (en 3e position),
	 *               - et la commande de création (en 4e position).
	 * @return la référence du conteneur après ajout.
	 */
	@Override
	public Reference run(Reference receiver, SNode method) {
		try {
			// Environnement du conteneur (ex : celui de "space")
			Environment spaceEnv = receiver.getEnvironment();

			// Nom choisi pour le nouvel élément
			String elementName = method.get(2).contents();

			// Conteneur cible (ex : GSpace)
			GContainer container = (GContainer) receiver.getReceiver();

			// Partie de la commande qui génère le nouvel élément (ex : (Rect new))
			SNode elementCreation = method.get(3);
			String className = elementCreation.get(0).contents();

			// Recherche de la classe dans l'environnement
			Reference classRef = spaceEnv.getReferenceByName(className);

			// Création de l'élément via la commande "new"
			Reference newElementRef = classRef.run(elementCreation);

			// Création d'un environnement propre à l'élément
			Environment newEnv = new Environment();
			newEnv.setRoot(spaceEnv); // hérite de l’environnement parent
			newElementRef.setEnvironment(newEnv);

			// Enregistrement dans l’environnement parent (ex : "space")
			spaceEnv.addReference(elementName, newElementRef);

			// Ajout à la scène
			container.addElement((GElement) newElementRef.getReceiver());

			// Affichage de debug
			System.out.println("Références dans l'environnement après ajout :");
			for (String ref : spaceEnv.variables.keySet()) {
				System.out.println("- " + ref);
			}

			container.repaint(); // rafraîchit l’affichage

			return receiver;

		} catch (Exception e) {
			System.err.println("Erreur ajout elt");
			e.printStackTrace();
			return receiver;
		}
	}
}
