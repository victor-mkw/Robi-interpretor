package exercice6;

import stree.parser.SNode;

/**
 * Classe Interpreter
 * -------------------
 * Interpréteur de commandes issues de scripts S-expression.
 * Il extrait le nom du receveur depuis l'expression, retrouve son environnement d'exécution
 * (même dans le cas de chemins imbriqués comme "space.obj1.obj2"), puis exécute la commande.
 *
 * Dépendance :
 * - SNode : structure représentant une ligne de script.
 * - Environment : structure de noms et de références.
 * - Reference : objet cible sur lequel les commandes sont exécutées.
 */
public class Interpreter {

	/**
	 * Méthode compute
	 * ----------------
	 * Exécute une commande en localisant le receveur dans l’environnement.
	 *
	 * @param environment Environnement global (racine) où chercher les références.
	 * @param next Ligne de commande sous forme d’arbre S-expression.
	 *
	 * Étapes :
	 * 1. Récupère le nom complet de l'objet (ex : "space.obj1").
	 * 2. Extrait le nom local du receveur (ex : "obj1").
	 * 3. Accède à l’environnement associé via `getEnvironment`.
	 * 4. Récupère la référence puis exécute la commande.
	 */
	public void compute(Environment environment, SNode next) {
		String fullPath = next.get(0).contents();
		String receiverName = fullPath;

		// Si le nom est hiérarchique, extraire le dernier segment (le vrai receveur)
		if (fullPath.lastIndexOf(".") != -1) {
			receiverName = fullPath.substring(fullPath.lastIndexOf(".") + 1);
		}

		// Trouver l’environnement dans lequel le receveur est défini
		Environment env = getEnvironment(environment, fullPath);

		System.out.println("Receveur : " + receiverName);

		// Récupérer et exécuter la commande sur le bon receveur
		Reference receiver = env.getReferenceByName(receiverName);
		receiver.run(next);
	}

	/**
	 * Méthode getEnvironment
	 * ------------------------
	 * Résout récursivement l’environnement d’un objet dans un chemin hiérarchique.
	 *
	 * Exemple : pour "space.obj1.obj2", on retourne l’environnement de "obj2".
	 *
	 * @param environment Environnement global de départ.
	 * @param fullPath Nom complet hiérarchique du type "a.b.c".
	 * @return Environnement où se trouve le dernier objet du chemin.
	 *
	 * Algorithme :
	 * - Découpe le chemin à chaque ".".
	 * - Traverse les références une à une en descendant dans les sous-environnements.
	 */
	public Environment getEnvironment(Environment environment, String fullPath) {
		String receiverName = fullPath;
		String[] receiverNameArray;
		Environment env = environment;

		if (fullPath.contains(".")) {
			// Supprimer le dernier segment (le nom du receveur)
			fullPath = fullPath.substring(0, fullPath.lastIndexOf("."));
			receiverNameArray = fullPath.split("\\.");

			// Debug : afficher l'environnement actuel
			for (String ref : env.variables.keySet()) {
				System.out.println("- " + ref);
			}

			// Parcourir chaque segment du chemin pour atteindre l’environnement cible
			for (String s : receiverNameArray) {
				System.out.println("Environment : " + s);
				env = env.getReferenceByName(s).getEnvironment();
			}

			// Debug : afficher l’environnement trouvé
			for (String ref : env.variables.keySet()) {
				System.out.println("- " + ref);
			}
		}
		return env;
	}
}
