package exercice5.Exercice5;

import exercice5.Exercice5.*;

import graphicLayer.*;
import stree.parser.SNode;
import stree.parser.SParser;
import tools.Tools;

import java.awt.*;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/**
 * Classe Exercice5
 * -----------------
 * Classe principale du projet. Elle initialise l’environnement graphique, 
 * configure les commandes disponibles, puis lance une boucle interactive permettant 
 * d’exécuter des commandes S-expression entrées par l’utilisateur.
 *
 * Dépendances :
 * - GSpace, GRect, GOval, GImage, GString : éléments graphiques utilisables dans la scène.
 * - Environment : structure de données contenant les références des objets créés.
 * - Reference : encapsule un objet et les commandes associées.
 * - Command : interface des commandes.
 * - Tools : utilitaire pour la lecture clavier.
 * - SParser/SNode : pour parser et représenter les S-expressions.
 *
 * Variable d’instance :
 * - environment : contient toutes les références nommées accessibles depuis le script.
 */
public class Exercice5 {
	/** Environnement d’exécution contenant les objets nommés */
	Environment environment = new Environment();

	/**
	 * Constructeur Exercice5
	 * -----------------------
	 * Initialise la fenêtre graphique, les références, et les commandes de base.
	 * Associe chaque classe graphique à sa commande de création.
	 * Prépare l’environnement avec les mots-clés utilisables dans les scripts.
	 */
	public Exercice5() {
		// Création et affichage de la fenêtre
		GSpace space = new GSpace("Exercice 5", new Dimension(200, 100));
		space.open();

		// Création de références
		Reference spaceRef = new Reference(space);
		Reference rectClassRef = new Reference(GRect.class);
		Reference ovalClassRef = new Reference(GOval.class);
		Reference imageClassRef = new Reference(GImage.class);
		Reference stringClassRef = new Reference(GString.class);

		// Commandes associées à la scène "space"
		spaceRef.addCommand("setColor", new SetColor());
		spaceRef.addCommand("sleep", new Sleep());
		spaceRef.addCommand("setDim", new SetDim());
		spaceRef.addCommand("add", new AddElement(environment));
		spaceRef.addCommand("del", new DelElement(environment));

		// Commandes associées aux classes (création d’objets dynamiques)
		rectClassRef.addCommand("new", new NewElement(environment));
		ovalClassRef.addCommand("new", new NewElement(environment));
		imageClassRef.addCommand("new", new NewImage());
		stringClassRef.addCommand("new", new NewString());

		// Ajout des références à l’environnement
		environment.addReference("space", spaceRef);
		environment.addReference("Rect", rectClassRef);
		environment.addReference("Oval", ovalClassRef);
		environment.addReference("Image", imageClassRef);
		environment.addReference("Label", stringClassRef);

		// Démarre la boucle interactive
		this.mainLoop();
	}

	/**
	 * Boucle interactive principale (REPL)
	 * -------------------------------------
	 * Affiche un prompt, lit une ou plusieurs S-expressions saisies par l'utilisateur,
	 * les compile et les exécute en appelant l’interpréteur.
	 */
	private void mainLoop() {
		while (true) {
			// Affichage du prompt
			System.out.print("> ");
			
			// Lecture clavier
			String input = Tools.readKeyboard();
			
			// Parsing du script
			SParser<SNode> parser = new SParser<>();
			List<SNode> compiled = null;
			try {
				compiled = parser.parse(input);
			} catch (IOException e) {
				e.printStackTrace();
			}

			// Exécution des instructions compilées
			Iterator<SNode> itor = compiled.iterator();
			while (itor.hasNext()) {
				new Interpreter().compute(environment, itor.next());
			}
		}
	}

	/**
	 * Méthode main
	 * -------------
	 * Point d’entrée du programme. Lance une instance d’Exercice5.
	 */
	public static void main(String[] args) {
		new Exercice5();
	}
}
