package exercice4_2;

import exercice4.Command;
import exercice4.Reference;
import graphicLayer.GElement;
import stree.parser.SNode;

import java.lang.reflect.InvocationTargetException;

// Classe NewElement : crée dynamiquement une nouvelle instance de GElement via réflexion
// et lui associe des commandes de base (setColor, translate, setDim)
public class NewElement implements Command {

	@Override
	public Reference run(Reference receiver, SNode method) {
		try {
			// Instancie dynamiquement un nouvel objet GElement
			@SuppressWarnings("unchecked")
			GElement e = ((Class<GElement>) receiver.getReceiver()).getDeclaredConstructor().newInstance();

			// Crée une nouvelle référence pour cet élément
			Reference ref = new Reference(e);

			// Ajoute des commandes utilisables par le nouvel élément
			ref.addCommand("setColor", new SetColor());
			ref.addCommand("translate", new Translate());
			ref.addCommand("setDim", new SetDim());

			// Retourne la nouvelle référence
			return ref;

		// Gestion des erreurs liées à la réflexion
		} catch (NoSuchMethodException | InvocationTargetException | InstantiationException | SecurityException e) {
			e.printStackTrace();
		} catch (IllegalAccessException | IllegalArgumentException e1) {
			e1.printStackTrace();
		} 
		return null; // Retourne null en cas d'échec
	}
}
