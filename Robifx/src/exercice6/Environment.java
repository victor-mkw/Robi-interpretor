package exercice6;

import java.util.HashMap;
import java.util.Map;

public class Environment {
	private Environment root;  // Environnement racine
	public Map<String, Reference> variables;

	public Environment() {
		this.variables = new HashMap<>();
	}


	public Reference getReferenceByName(String name) {
		Reference ref = this.variables.get(name);
		// Si la référence n'est pas trouvée et qu'on a un environnement racine, chercher dedans
		if (ref == null && this.root != null) {
			return this.root.getReferenceByName(name);
		}
		return ref;
	}


		public void addReference(String string, Reference spaceRef) {
			if (variables.containsKey(string)) {
				System.out.println("Variable already exists");
				return;
			}
			variables.put(string, spaceRef);
		}
		public void setRoot(Environment root) {
			this.root = root;
		}


	public void removeReference(String string) {
			variables.remove(string);
		}
	}