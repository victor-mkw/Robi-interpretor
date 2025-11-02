package exercice6;

import graphicLayer.GElement;
import stree.parser.SNode;

public class NewElement implements Command {
	@Override
	public Reference run(Reference receiver, SNode method) {
		try {
			@SuppressWarnings("unchecked")
			GElement e = ((Class<GElement>) receiver.getReceiver()).getDeclaredConstructor().newInstance();
			Reference ref = new Reference(e);

			// Ne pas initialiser un nouvel environnement
			// L'environnement sera défini par AddElement

			ref.addCommand("setColor", new SetColor());
			ref.addCommand("translate", new Translate());
			ref.addCommand("setDim", new SetDim());
			ref.addCommand("addScript", new Script(receiver.getEnvironment()));
			ref.addCommand("add", new AddElement());
			ref.addCommand("del", new DelElement());

			return ref;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
