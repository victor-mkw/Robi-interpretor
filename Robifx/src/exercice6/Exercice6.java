package exercice6;


 /*
	(space setColor black)  
	(robi setColor yellow) 
	(space sleep 2000) 
	(space setColor white)  
	(space sleep 1000) 	
	(space add robi (GRect new))
	(robi setColor green)
	(robi translate 100 50)
	(space del robi)
	(robi setColor red)		  
	(space sleep 1000)
	(robi translate 100 0)
	(space sleep 1000)
	(robi translate 0 50)
	(space sleep 1000)
	(robi translate -100 0)
	(space sleep 1000)
	(robi translate 0 -40) ) 

	
(space add robi (rect.class new))
(robi translate 130 50)
(robi setColor yellow)
(space add momo (oval.class new))
(momo setColor red)
(momo translate 80 80)
(space add pif (image.class new alien.gif))
(pif translate 100 0)
(space add hello (label.class new "Hello world"))
(hello translate 10 10)
(hello setColor black)

*/


import graphicLayer.*;
import stree.parser.SNode;
import stree.parser.SParser;
import tools.Tools;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;


/*
class NewElement implements Command {
	public Reference run(Reference reference, SNode method) {
		try {
			@SuppressWarnings("unchecked")
			GElement e = ((Class<GElement>) reference.getReceiver()).getDeclaredConstructor().newInstance();
			Reference ref = new Reference(e);
			ref.addCommand("setColor", new SetColor());
			ref.addCommand("translate", new Translate());
			ref.addCommand("setDim", new SetDim());
			return ref;
		} catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException
				| NoSuchMethodException | SecurityException e) {
			e.printStackTrace();
		}
		return null;
	}
}
*/

public class Exercice6 {
	// Une seule variable d'instance
	Environment root = new Environment();
	GSpace space;

	public Exercice6() {
		space = new GSpace("Exercice 6", new Dimension(200, 100));
		space.open();

		Reference spaceRef = new Reference(space);
		spaceRef.initEnvironment();

		Reference rectClassRef = new Reference(GRect.class);
		Reference ovalClassRef = new Reference(GOval.class);
		Reference imageClassRef = new Reference(GImage.class);
		Reference stringClassRef = new Reference(GString.class);

		spaceRef.addCommand("setColor", new SetColor());
		spaceRef.addCommand("sleep", new Sleep());
		spaceRef.addCommand("setDim", new SetDim());

		spaceRef.addCommand("add", new AddElement());
		spaceRef.addCommand("del", new DelElement());

		spaceRef.addCommand("addScript", new Script(root));
		
		rectClassRef.addCommand("new", new NewElement());
		ovalClassRef.addCommand("new", new NewElement());
		imageClassRef.addCommand("new", new NewImage());
		stringClassRef.addCommand("new", new NewString());

		root.addReference("space", spaceRef);
		root.addReference("Rect", rectClassRef);
		root.addReference("Oval", ovalClassRef);
		root.addReference("Image", imageClassRef);
		root.addReference("Label", stringClassRef);
	}
	
	public void mainLoop(String commandes) {
			// prompt
			System.out.print("> ");
			// lecture d'une serie de s-expressions au clavier (return = fin de la serie)
			// creation du parser
			SParser<SNode> parser = new SParser<>();
			// compilation
			List<SNode> compiled = null;
			try {
				compiled = parser.parse(commandes);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			// execution des s-expressions compilees
			Iterator<SNode> itor = compiled.iterator();
			while (itor.hasNext()) {
				new Interpreter().compute(root, itor.next());
			}
	}

	/**
	 * Capture l'état actuel de l'espace graphique en tant qu'image encodée en Base64.
	 * Utile pour transmettre l'image au client via le réseau.
	 *
	 * @return Chaîne de caractères contenant l'image encodée en Base64, ou null en cas d'erreur
	 */
	public String getSpaceImage() {
		// Convertir l'image en bytes
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		try {
			BufferedImage bufferedImage = new BufferedImage(space.getWidth(), space.getHeight(), BufferedImage.TYPE_INT_ARGB);
			Graphics2D g2d = bufferedImage.createGraphics();
			space.paint(g2d);
			g2d.dispose();

			ImageIO.write(bufferedImage, "png", baos);

			// Encoder en Base64
			return Base64.getEncoder().encodeToString(baos.toByteArray());
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}

/*	public static void main(String[] args) {
		Exercice6 exercice6 = new Exercice6();
	}*/
}