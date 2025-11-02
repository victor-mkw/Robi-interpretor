package exercice3;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import graphicLayer.GRect;
import graphicLayer.GSpace;
import stree.parser.SNode;
import stree.parser.SParser;
import tools.Tools;

/**
 * Classe Exercice3_0 :
 * ---------------------
 * Cette classe met en œuvre un interpréteur d’instructions graphiques à base de S-expressions,
 * en appliquant le **design pattern Command**. Chaque commande du script est transformée
 * en un objet `Command`, qui encapsule le comportement à exécuter.
 *
 * Objectif :
 * - Créer une scène graphique (fenêtre + rectangle "robi").
 * - Interpréter dynamiquement un script.
 * - Exécuter les actions en invoquant des objets `Command`.
 *
 * Dépendances :
 * - `graphicLayer` pour les éléments graphiques (GSpace, GRect).
 * - `stree.parser` pour le parsing des S-expressions.
 * - `tools.Tools` pour la conversion de noms de couleurs.
 *
 * Variables d’instance :
 * - space : la fenêtre graphique.
 * - robi  : le rectangle animé.
 * - script : la suite d’instructions à interpréter et exécuter.
 */
public class Exercice3_0 {
	GSpace space = new GSpace("Exercice 3", new Dimension(200, 100));
	GRect robi = new GRect();
	String script = "" +
	"   (space setColor black) " +
	"   (robi setColor yellow)" +
	"   (space sleep 1000)" +
	"   (space setColor white)\n" + 
	"   (space sleep 1000)" +
	"	(robi setColor red) \n" + 
	"   (space sleep 1000)" +
	"	(robi translate 100 0)\n" + 
	"	(space sleep 1000)\n" + 
	"	(robi translate 0 50)\n" + 
	"	(space sleep 1000)\n" + 
	"	(robi translate -100 0)\n" + 
	"	(space sleep 1000)\n" + 
	"	(robi translate 0 -40)";

	/**
	 * Constructeur :
	 * ---------------
	 * Initialise la scène, ajoute le rectangle, puis exécute le script.
	 */
	public Exercice3_0() {
		space.addElement(robi);
		space.open();
		this.runScript();
	}

	/**
	 * Méthode runScript :
	 * --------------------
	 * Parse les S-expressions du script et les transforme en objets `Command`.
	 * Chaque commande est ensuite exécutée en appelant sa méthode `run()`.
	 */
	private void runScript() {
		SParser<SNode> parser = new SParser<>();
		List<SNode> rootNodes = null;
		try {
			rootNodes = parser.parse(script);
		} catch (IOException e) {
			e.printStackTrace();
		}
		Iterator<SNode> itor = rootNodes.iterator();
		while (itor.hasNext()) {
			this.run(itor.next());
		}
	}

	/**
	 * Méthode run :
	 * --------------
	 * Transforme une instruction en un objet `Command` puis l'exécute.
	 * Si aucune commande ne correspond, lève une erreur.
	 */
	private void run(SNode expr) {
		Command cmd = getCommandFromExpr(expr);
		if (cmd == null)
			throw new Error("unable to get command for: " + expr);
		cmd.run();
	}

	/**
	 * Méthode getCommandFromExpr :
	 * -----------------------------
	 * Interprète une expression sous forme `(objet commande [paramètres])`
	 * et retourne l'objet Command correspondant à exécuter.
	 *
	 * Exemples :
	 * - (space setColor black) → SpaceChangeColor
	 * - (robi translate 100 0) → RobiTranslate
	 */
	Command getCommandFromExpr(SNode expr) {
		String objet    = expr.get(0).contents();
		String commande = expr.get(1).contents();

		if (objet.equals("space")) {
			if (commande.equals("setColor")) {
				String colorName = expr.get(2).contents();
				return new SpaceChangeColor(Tools.getColorByName(colorName));
			} else if (commande.equals("sleep")) {
				int duree = Integer.parseInt(expr.get(2).contents());
				return new SleepCommand(duree);
			}
		} else if (objet.equals("robi")) {
			if (commande.equals("translate")) {
				int x = Integer.parseInt(expr.get(2).contents());
				int y = Integer.parseInt(expr.get(3).contents());
				return new RobiTranslate(x, y);
			} else if (commande.equals("setColor")) {
				String colorName = expr.get(2).contents();
				return new RobiChangeColor(Tools.getColorByName(colorName));
			}
		}

		throw new Error("Command not recognized: " + expr);
	}

	/**
	 * Méthode main :
	 * ---------------
	 * Point d’entrée de l’application.
	 */
	public static void main(String[] args) {
		new Exercice3_0();
	}

	// ======================
	// Interfaces & Commandes
	// ======================

	/** Interface Command :
	 *  Chaque commande implémente cette interface et doit définir la méthode run().
	 */
	public interface Command {
		void run();
	}

	/** Classe SpaceChangeColor :
	 *  Commande pour changer la couleur de fond de la fenêtre.
	 */
	public class SpaceChangeColor implements Command {
		Color newColor;
		public SpaceChangeColor(Color newColor) {
			this.newColor = newColor;
		}
		@Override
		public void run() {
			space.setColor(newColor);
		}
	}

	/** Classe RobiTranslate :
	 *  Commande pour déplacer robi dans une direction donnée.
	 */
	public class RobiTranslate implements Command {
		Point p;
		public RobiTranslate(int x, int y) {
			this.p = new Point(x, y);
		}
		@Override
		public void run() {
			robi.translate(p);
		}
	}

	/** Classe RobiChangeColor :
	 *  Commande pour changer la couleur du rectangle robi.
	 */
	public class RobiChangeColor implements Command {
		Color newColor;
		public RobiChangeColor(Color newColor) {
			this.newColor = newColor;
		}
		@Override
		public void run() {
			robi.setColor(newColor);
		}
	}

	/** Classe SleepCommand :
	 *  Commande pour effectuer une pause pendant une durée donnée (en ms).
	 */
	public class SleepCommand implements Command {
		int duree;
		public SleepCommand(int d) {
			this.duree = d;
		}
		@Override
		public void run() {
			try {
				Thread.sleep(this.duree);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
