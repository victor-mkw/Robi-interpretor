package exercice5.Exercice5;

import stree.parser.SNode;
import tools.Tools;

/**
 * Classe Sleep
 * -------------
 * Commande permettant de mettre en pause l’exécution pendant une durée donnée.
 * Utilisable dans une expression de type :
 * (space sleep 1000)
 *
 * Dépendances :
 * - Tools : fournit une méthode utilitaire `sleep(int ms)` encapsulant Thread.sleep.
 * - SNode : structure représentant la commande à exécuter.
 */
public class Sleep implements Command {

	/**
	 * Méthode run
	 * -----------
	 * Met en pause l’exécution pendant un certain nombre de millisecondes.
	 *
	 * @param receiver référence sur laquelle la commande est appliquée (généralement ignorée ici).
	 * @param method S-expression contenant la durée du délai (en 3e position).
	 * @return la même référence (receiver), inchangée.
	 */
	@Override
	public Reference run(Reference receiver, SNode method) {
		Tools.sleep(Integer.parseInt(method.get(2).contents()));
        return receiver;
	}
}
