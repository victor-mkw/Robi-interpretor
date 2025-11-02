package exercice6;

import graphicLayer.GContainer;
import graphicLayer.GElement;
import stree.parser.SNode;


public class AddElement implements Command {
	@Override
	public Reference run(Reference receiver, SNode method) {
		try {
			Environment spaceEnv = receiver.getEnvironment();
			String elementName = method.get(2).contents();
			GContainer container = (GContainer) receiver.getReceiver();
			SNode elementCreation = method.get(3);

			String className = elementCreation.get(0).contents();
			Reference classRef = spaceEnv.getReferenceByName(className);
			Reference newElementRef = classRef.run(elementCreation);

			// Créer un nouvel environnement pour l'élément
			Environment newEnv = new Environment();
			// Définir l'environnement de space comme racine
			newEnv.setRoot(spaceEnv);
			newElementRef.setEnvironment(newEnv);

			// Ajouter la référence dans l'environnement de space
			spaceEnv.addReference(elementName, newElementRef);
			container.addElement((GElement) newElementRef.getReceiver());

			System.out.println("Références dans l'environnement après ajout :");
			for (String ref : spaceEnv.variables.keySet()) {
				System.out.println("- " + ref);
			}

			container.repaint();
			return receiver;
		} catch (Exception e) {
			System.err.println("Erreur ajout elt");
			e.printStackTrace();
			return receiver;
		}
	}
}


