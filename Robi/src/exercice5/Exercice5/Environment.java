package exercice5.Exercice5;

import java.util.HashMap;

/**
 * Classe Environment
 * ------------------
 * Gère l’ensemble des objets accessibles par nom dans l’environnement courant.
 *
 * Variables :
 * - variables : table de hachage associant chaque nom à une référence (`Reference`).
 *
 * Méthodes :
 * - getReferenceByName : récupère une référence à partir de son nom.
 * - addReference : ajoute une référence à l’environnement.
 * - removeReference : supprime une référence.
 */
public class Environment {
	HashMap<String, Reference> variables;

	public Environment() {
		variables = new HashMap<String, Reference>();
	}

	public Reference getReferenceByName(String receiverName) {
		return variables.get(receiverName);
	}

	public void addReference(String string, Reference spaceRef) {
		variables.put(string, spaceRef);
	}

	public void removeReference(String string) {
		variables.remove(string);
	}
}
