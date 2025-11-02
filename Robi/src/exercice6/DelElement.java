package exercice6;

import graphicLayer.GContainer;
import graphicLayer.GElement;
import stree.parser.SNode;

/**
 * Classe DelElement
 * ------------------
 * Commande permettant de supprimer un élément graphique d’un conteneur (ex : GSpace),
 * et de retirer sa référence de l’environnement.
 * Cette commande est déclenchée par une S-expression de type :
 * (space del monObjet)
 *
 * Dépendances :
 * - GContainer : conteneur graphique (fenêtre ou élément contenant d'autres éléments).
 * - GElement : élément graphique pouvant être supprimé.
 * - Environment : utilisé pour retrouver et supprimer la référence par son nom.
 * - Reference : encapsule l’objet manipulé.
 * - SNode : structure représentant la commande S-expression.
 */
public class DelElement implements Command {

	/**
	 * Méthode run
	 * -----------
	 * Supprime un élément graphique identifié par son nom depuis un conteneur,
	 * et supprime la référence correspondante dans l’environnement.
	 *
	 * @param receiver référence vers le conteneur (ex : "space").
	 * @param method S-expression contenant le nom de l’élément à supprimer (en 3e position).
	 * @return la référence du conteneur après la suppression.
	 */
	@Override
	public Reference run(Reference receiver, SNode method) {
		try {
			Environment environment = receiver.getEnvironment();

			String elementName = method.get(2).contents(); // nom de l’élément à retirer

			GContainer container = (GContainer) receiver.getReceiver();

			Reference elementRef = environment.getReferenceByName(elementName);

			if (elementRef == null) {
				System.err.println("Element not found: " + elementName);
				return receiver;
			}

			GElement element = (GElement) elementRef.getReceiver();
			container.removeElement(element);                  // suppression graphique
			environment.removeReference(elementName);          // suppression logique
			container.repaint();                               // rafraîchissement visuel

			return receiver;
		} catch (Exception e) {
			System.err.println("Pas d'elt trouvé");
			e.printStackTrace();
			return receiver;
		}
	}

	/**
	 * Méthode delReferences (incomplète)
	 * -----------------------------------
	 * Prévue pour une suppression récursive (par ex. supprimer aussi les enfants d’un conteneur),
	 * mais non encore implémentée.
	 *
	 * @param element élément graphique à explorer.
	 * @return 0 (valeur de retour par défaut).
	 */
	public int delReferences(GElement element) {
		// À compléter si besoin d’une suppression récursive
		return 0;
	}
}
