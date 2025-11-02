package exercice6;

import stree.parser.SNode;
import tools.Tools;

/**
 * Classe Sleep
 * --------------
 * Commande permettant de mettre l’exécution en pause pendant une durée donnée
 * (en millisecondes). Elle est utile pour insérer des délais dans les animations
 * ou les séquences d’instructions.
 *
 * Dépendances :
 * - Tools.sleep() : méthode utilitaire encapsulant Thread.sleep().
 * - SNode : structure représentant la commande (S-expression).
 */
public class Sleep implements Command {

	/**
	 * Méthode run
	 * ------------
	 * Interprète une commande de type `(space sleep 1000)` et bloque
	 * l’exécution pendant la durée indiquée (en millisecondes).
	 *
	 * @param receiver Référence vers l’objet ciblé (non utilisé ici).
	 * @param method S-expression dont la 3e valeur correspond à la durée du délai.
	 * @return La même référence, inchangée.
	 *
	 * Algorithme :
	 * 1. Extraire la durée depuis la commande.
	 * 2. Appeler Tools.sleep() avec cette durée.
	 */
	@Override
	public Reference run(Reference receiver, SNode method) {
		Tools.sleep(Integer.parseInt(method.get(2).contents()));
        return receiver;
	}
}
