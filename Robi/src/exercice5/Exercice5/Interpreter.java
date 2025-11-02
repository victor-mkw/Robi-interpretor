package exercice5.Exercice5;

import stree.parser.SNode;

/**
 * Classe Interpreter
 * -------------------
 * Cette classe joue le rôle d’interpréteur : elle exécute une commande décrite 
 * sous forme de S-expression en identifiant l'objet concerné et la commande à appliquer.
 *
 * Dépendances :
 * - Environment : utilisé pour retrouver la référence de l’objet ciblé par son nom.
 * - SNode : représente une S-expression structurée (ex : (robi setColor red)).
 * - Reference : encapsule un objet cible et ses commandes disponibles.
 */
public class Interpreter {

	/**
	 * Méthode compute
	 * ----------------
	 * Exécute une instruction (S-expression) sur un objet identifié dans l’environnement.
	 *
	 * @param environment environnement global contenant les objets nommés.
	 * @param next        instruction sous forme de S-expression à exécuter.
	 *
	 * Étapes :
	 * - récupère le nom du receveur dans l’expression (position 0),
	 * - obtient la référence correspondante depuis l’environnement,
	 * - exécute la commande via `Reference.run()`.
	 */
	public void compute(Environment environment, SNode next) {
		String receiverName = next.get(0).contents(); // ex: "robi"
		System.out.println("Interpreteur: " + receiverName);

		Reference receiver = environment.getReferenceByName(receiverName);
		receiver.run(next);
	}
}
