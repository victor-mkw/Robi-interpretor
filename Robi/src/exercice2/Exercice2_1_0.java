package exercice2;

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
 * Classe Exercice2_1_0 :
 * -----------------------
 * Cette classe illustre l'utilisation de scripts en S-expressions (style Lisp) pour contrôler dynamiquement
 * une scène graphique. Elle :
 * 1. Crée une fenêtre graphique (GSpace) avec un rectangle (GRect nommé robi).
 * 2. Interprète un script contenant des commandes sur la couleur et les déplacements.
 * 3. Exécute ces commandes dynamiquement.
 *
 * Dépendances :
 * - graphicLayer : pour l'affichage graphique (fenêtre + forme).
 * - stree.parser : pour l'analyse syntaxique des S-expressions.
 * - tools.Tools : pour convertir des noms de couleurs en objets `Color`.
 *
 * Variables d’instance :
 * - space : fenêtre graphique de 500x500 pixels.
 * - robi : rectangle rouge qui sera animé selon les commandes du script.
 * - script : suite d'instructions décrites en S-expressions à interpréter.
 */
public class Exercice2_1_0 {
	GSpace space = new GSpace("Exercice 2_1", new Dimension(500, 500));
	GRect robi = new GRect();
	String script = "(space color white) "
			+ "(robi color red) "
			+ "(robi translate 10 0) "
			+ "(space sleep 100) "
			+ "(robi translate 0 10) "
			+ "(space sleep 100) "
			+ "(robi translate -10 0) "
			+ "(space sleep 100) "
			+ "(robi translate 0 -10)";

	/**
	 * Constructeur :
	 * ---------------
	 * - Ajoute robi à la scène graphique.
	 * - Ouvre la fenêtre.
	 * - Lance l'interprétation du script.
	 */
	public Exercice2_1_0() {
		space.addElement(robi);
		space.open();
		this.runScript();
	}

	/**
	 * Méthode runScript :
	 * --------------------
	 * Parse le script en S-expressions puis exécute chaque commande.
	 */
	private void runScript() {
		SParser<SNode> parser = new SParser<>();
		List<SNode> rootNodes = null;
		try {
			rootNodes = parser.parse(script); // Analyse syntaxique
		} catch (IOException e) {
			e.printStackTrace();
		}

		// Exécution de chaque commande une par une
		Iterator<SNode> itor = rootNodes.iterator();
		while (itor.hasNext()) {
			this.run(itor.next());
		}
	}
	
	/**
	 * Méthode run :
	 * --------------
	 * Interprète et exécute une instruction simple du script.
	 * Chaque instruction est une S-expression de type (cible action [paramètres]).
	 *
	 * Exemple :
	 * - (space color white)
	 * - (robi translate 10 0)
	 * - (space sleep 100)
	 *
	 * @param expr L'expression à exécuter.
	 */
	private void run(SNode expr) {
        String cible = expr.get(0).contents();    // cible de l'action : "space" ou "robi"
        String action = expr.get(1).contents();   // nom de l'action : "color", "translate", "sleep"

		switch(cible) {
			// Commandes appliquées à la scène graphique
	        case "space":
	            String param = expr.get(2).contents();

	            if (action.equals("color")) {
	                space.setColor(Tools.getColorByName(param));
	            } else if (action.equals("sleep")) {
	                try {
	                    int duration = Integer.parseInt(param);
	                    Thread.sleep(duration);  // pause en millisecondes
	                } catch (InterruptedException e) {
	                    e.printStackTrace();
	                }
	            }
	            break;

	        // Commandes appliquées au rectangle robi
	        case "robi":
	            if (action.equals("translate")) {
	                // Récupère les deux paramètres x et y
	                int x = Integer.parseInt(expr.get(2).contents());
	                int y = Integer.parseInt(expr.get(3).contents());
	                robi.translate(new Point(x, y));
	            } else if (action.equals("color")) {
	                String colorName = expr.get(2).contents();
	                robi.setColor(Tools.getColorByName(colorName));
	            }
	            break;

	        // Commande inconnue ou erreur
	        default:
	            System.out.println("Commande inconnue : " + cible);
	            break;
	    }
	}

	/**
	 * Méthode main :
	 * ----------------
	 * Point d'entrée du programme. Crée une instance de la classe et déclenche l'exécution.
	 */
	public static void main(String[] args) {
		new Exercice2_1_0();
	}
}
