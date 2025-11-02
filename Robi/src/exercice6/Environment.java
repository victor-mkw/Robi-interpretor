package exercice6;

import java.util.*;

/**
 * Classe Environment
 * -------------------
 * Représente un environnement d’exécution contenant des références nommées vers des objets.
 * C’est une table d’association (nom → Reference) utilisée pour exécuter dynamiquement
 * les commandes dans les scripts.
 *
 * Elle peut être imbriquée grâce à un lien vers un environnement "racine", ce qui permet
 * d’hériter de variables définies ailleurs, comme dans une portée parent.
 *
 * Dépendances :
 * - Reference : classe encapsulant un objet et ses commandes.
 */
public class Environment {

	/** Environnement parent, utilisé pour la résolution récursive des noms */
	private Environment root;

	/** Table des variables (nom → référence) */
	public Map<String, Reference> variables;

	/** Constructeur : initialise une table vide */
	public Environment() {
		this.variables = new HashMap<>();
	}

	/**
	 * Récupère une référence par son nom.
	 * Recherche d'abord dans l’environnement courant, puis dans la racine si non trouvée.
	 *
	 * @param name nom de la référence recherchée
	 * @return la référence trouvée ou null si elle n'existe pas
	 */
	public Reference getReferenceByName(String name) {
		Reference ref = this.variables.get(name);
		if (ref == null && this.root != null) {
			return this.root.getReferenceByName(name);
		}
		return ref;
	}

	/**
	 * Ajoute une nouvelle référence à l’environnement.
	 * Si une référence existe déjà avec ce nom, elle n’est pas remplacée.
	 *
	 * @param string nom de la variable à enregistrer
	 * @param spaceRef référence à associer
	 */
	public void addReference(String string, Reference spaceRef) {
		if (variables.containsKey(string)) {
			System.out.println("Variable already exists");
			return;
		}
		variables.put(string, spaceRef);
	}

	/**
	 * Définit un environnement racine pour permettre une résolution en chaîne.
	 *
	 * @param root environnement parent
	 */
	public void setRoot(Environment root) {
		this.root = root;
	}

	/**
	 * Supprime une référence de l’environnement courant.
	 *
	 * @param string nom de la variable à supprimer
	 */
	public void removeReference(String string) {
		variables.remove(string);
	}
}
