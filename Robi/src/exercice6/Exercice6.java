package exercice6;

import graphicLayer.*;
import stree.parser.SNode;
import stree.parser.SParser;
import tools.Tools;

import java.awt.*;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/**
 * Classe Exercice6 :
 * -------------------
 * Cette classe constitue le point d’entrée de l’application interactive.
 * Elle initialise un espace graphique (GSpace), configure les références principales
 * et leurs commandes, et lance une boucle d’exécution continue de scripts S-expression.
 *
 * Variables d’instance :
 * - Environment root : environnement racine global, contenant les références disponibles.
 *
 * Dépendances :
 * - GSpace, GRect, GOval, GImage, GString : composants graphiques.
 * - Environment, Reference, Command : architecture de l’interpréteur.
 * - SParser, SNode : parser de scripts S-expr.
 * - Tools : utilitaire pour lecture clavier.
 */
public class Exercice6 {

	// Environnement racine global dans lequel les références nommées sont enregistrées
	Environment root = new Environment();

	/**
	 * Constructeur Exercice6 :
	 * -------------------------
	 * Initialise la scène graphique, enregistre les objets de base (space, Rect, Oval...),
	 * ajoute les commandes utilisables (setColor, add, del, etc.) à chaque référence concernée,
	 * puis lance la boucle interactive de traitement des scripts utilisateur.
	 */
	public Exercice6(boolean isOneShot) {
		// Création et affichage de la fenêtre principale
		GSpace space = new GSpace("Exercice 6", new Dimension(200, 100));
		space.open();

		// Référence associée à la fenêtre graphique
		Reference spaceRef = new Reference(space);
		spaceRef.initEnvironment(); // chaque élément a son propre environnement local

		// Références vers les classes manipulables par le script
		Reference rectClassRef = new Reference(GRect.class);
		Reference ovalClassRef = new Reference(GOval.class);
		Reference imageClassRef = new Reference(GImage.class);
		Reference stringClassRef = new Reference(GString.class);

		// Commandes associées à l'espace principal
		spaceRef.addCommand("setColor", new SetColor());
		spaceRef.addCommand("sleep", new Sleep());
		spaceRef.addCommand("setDim", new SetDim());
		spaceRef.addCommand("add", new AddElement());
		spaceRef.addCommand("del", new DelElement());
		spaceRef.addCommand("addScript", new Script(root)); // ajout de script utilisateur

		// Commandes "new" associées aux classes de création dynamique
		rectClassRef.addCommand("new", new NewElement());
		ovalClassRef.addCommand("new", new NewElement());
		imageClassRef.addCommand("new", new NewImage());
		stringClassRef.addCommand("new", new NewString());

		// Enregistrement des références dans l’environnement global
		root.addReference("space", spaceRef);
		root.addReference("Rect", rectClassRef);
		root.addReference("Oval", ovalClassRef);
		root.addReference("Image", imageClassRef);
		root.addReference("Label", stringClassRef);

		// Vérifie si l'instance est un exemple
		if (!isOneShot) {
			// Lancement de la boucle de lecture-interprétation
			this.mainLoop();
		}

	}

	/**
	 * Fonction mainLoop :
	 * --------------------
	 * Boucle REPL (Read-Eval-Print Loop) permettant à l’utilisateur de saisir dynamiquement
	 * des scripts sous forme de S-expressions. Chaque ligne est :
	 * - lue au clavier,
	 * - compilée en structure arborescente (SNode),
	 * - transmise à un interpréteur qui exécute chaque commande.
	 *
	 * Algorithme :
	 * 1. Afficher un prompt `>`.
	 * 2. Lire une ou plusieurs S-expressions depuis le clavier.
	 * 3. Utiliser le SParser pour parser les lignes en objets SNode.
	 * 4. Exécuter chaque SNode via l'interpréteur avec accès à l’environnement global.
	 */
	private void mainLoop() {
		while (true) {
			// prompt utilisateur
			System.out.print("> ");
			
			// lecture clavier
			String input = Tools.readKeyboard();

			// initialisation du parser
			SParser<SNode> parser = new SParser<>();
			List<SNode> compiled = null;

			// parsing du script en structure arborescente
			try {
				compiled = parser.parse(input);
			} catch (IOException e) {
				e.printStackTrace();
			}

			// exécution de chaque commande
			Iterator<SNode> itor = compiled.iterator();
			while (itor.hasNext()) {
				new Interpreter().compute(root, itor.next());
			}
		}
	}
	/**
	 * Fonction oneShot :
	 * --------------------
	 * Permet d'exécuter le script sous forme de S-expression passé en paramètre :
	 * - argument compilé en structure arborescente (SNode),
	 * - transmis à un interpréteur qui exécute chaque commande.
	 *
	 * Algorithme :
	 * 1. Utiliser le SParser pour parser les lignes passée en argument en objets SNode.
	 * 2. Exécuter chaque SNode via l'interpréteur avec accès à l’environnement global.
	 */
    public void oneShot(String script) {
		// initialisation du parser
		SParser<SNode> parser = new SParser<>();
		List<SNode> compiled = null;

		// parsing du script en structure arborescente
		try {
			compiled = parser.parse(script);
		} catch (IOException e) {
			e.printStackTrace();
		}

		// exécution de chaque commande
		Iterator<SNode> itor = compiled.iterator();
		while (itor.hasNext()) {
			new Interpreter().compute(root, itor.next());
		}
    }

	/**
	 * Méthode main
	 * --------------------
	 * Créer une instance de l'exercice avec utilisation du terminal
	 * @param args inutilisé
	 */
	public static void main(String[] args) {
		Exercice6 exercice6 = new Exercice6(false);
	}
}
