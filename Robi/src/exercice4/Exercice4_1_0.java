package exercice4; 

import java.awt.Color;

// 
//	(space setColor black)  
//	(robi setColor yellow) 
//	(space sleep 2000) 
//	(space setColor white)  
//	(space sleep 1000) 	
//	(robi setColor red)		  
//	(space sleep 1000)
//	(robi translate 100 0)
//	(space sleep 1000)
//	(robi translate 0 50)
//	(space sleep 1000)
//	(robi translate -100 0)
//	(space sleep 1000)
//	(robi translate 0 -40) ) 
//

import java.awt.Dimension;
import java.awt.Point;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.HashMap;


import graphicLayer.GRect;
import graphicLayer.GSpace;
import stree.parser.SNode;
import stree.parser.SParser;
import tools.Tools;

public class Exercice4_1_0 {
	// Une seule variable d'instance
	Environment environment = new Environment();

	public Exercice4_1_0() {
		// space et robi sont temporaires ici
		GSpace space = new GSpace("Exercice 4", new Dimension(200, 100));
		GRect robi = new GRect();

		space.addElement(robi);
		space.open();

		Reference spaceRef = new Reference(space);
		Reference robiRef = new Reference(robi);

		// Initialisation des references : on leur ajoute les primitives qu'elles
		// comprenent
		//
		spaceRef.addCommand("setColor", new Command() {
		    @Override
		    public Reference run(Reference receiver, SNode method) {
		        Color c = Tools.getColorByName(method.get(2).contents());
		        ((GSpace) receiver.getReceiver()).setColor(c);
		        return receiver;
		    }
		});

		robiRef.addCommand("setColor", new Command() {
		    @Override
		    public Reference run(Reference receiver, SNode method) {
		        Color c = Tools.getColorByName(method.get(2).contents());
		        ((GRect) receiver.getReceiver()).setColor(c);
		        return receiver;
		    }
		});

		robiRef.addCommand("translate", new Command() {
		    @Override
		    public Reference run(Reference receiver, SNode method) {
		        int x = Integer.parseInt(method.get(2).contents());
		        int y = Integer.parseInt(method.get(3).contents());
		        ((GRect) receiver.getReceiver()).translate(new Point(x, y));
		        return receiver;
		    }
		});

		spaceRef.addCommand("sleep", new Command() {
		    @Override
		    public Reference run(Reference receiver, SNode method) {
		        Tools.sleep(Integer.parseInt(method.get(2).contents()));
		        return receiver;
		    }
		});
		
		//

		// Enrigestrement des references dans l'environement par leur nom
		environment.addReference("space", spaceRef);
		environment.addReference("robi", robiRef);

		this.mainLoop();
	}

	private void mainLoop() {
		while (true) {
			// prompt
			System.out.print("> ");
			// lecture d'une serie de s-expressions au clavier (return = fin de la serie)
			String input = Tools.readKeyboard();
			// creation du parser
			SParser<SNode> parser = new SParser<>();
			// compilation
			List<SNode> compiled = null;
			try {
				compiled = parser.parse(input);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			// execution des s-expressions compilees
			Iterator<SNode> itor = compiled.iterator();
			while (itor.hasNext()) {
				this.run((SNode) itor.next());
			}
		}
	}
	
	private void run(SNode expr) {
		// quel est le nom du receiver
		String receiverName = expr.get(0).contents();
		// quel est le receiver
		Reference receiver = environment.getReferenceByName(receiverName);
		// demande au recever d'execute la s-expression compil
		receiver.run(expr);
	}

	public static void main(String[] args) {
		new Exercice4_1_0();
	}
	

	
	


}