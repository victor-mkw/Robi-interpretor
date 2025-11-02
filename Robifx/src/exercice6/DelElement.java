package exercice6;


import graphicLayer.GContainer;
import graphicLayer.GElement;
import stree.parser.SNode;

public class DelElement implements Command {

	@Override
	public Reference run(Reference receiver, SNode method) {
		try {
			Environment environment = receiver.getEnvironment();

			String elementName = method.get(2).contents();

			GContainer container = (GContainer) receiver.getReceiver();

			Reference elementRef = environment.getReferenceByName(elementName);

			if (elementRef == null) {
				System.err.println("Element not found: " + elementName);
				return receiver;
			}

			GElement element = (GElement) elementRef.getReceiver();
			container.removeElement(element);

			environment.removeReference(elementName);

			container.repaint();

			return receiver;
		} catch (Exception e) {
			System.err.println("Pas d'elt trouvé");
			e.printStackTrace();
			return receiver;
		}
	}

	public int delReferences(GElement element) {
//		if ()
		return 0;
	}
}
