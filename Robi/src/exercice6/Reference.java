package exercice6;

import graphicLayer.GImage;
import graphicLayer.GOval;
import graphicLayer.GRect;
import graphicLayer.GString;
import stree.parser.SNode;

import java.util.HashMap;
import java.util.Map;

/**
 * Classe Reference
 * ------------------
 * Cette classe encapsule un objet graphique ou une classe Java,
 * et lui associe dynamiquement des commandes (`Command`) ou des scripts (`ExecScript`).
 * Elle permet ainsi de centraliser toutes les interactions possibles avec un objet.
 *
 * Dépendances :
 * - Command : interface de toutes les commandes appelables.
 * - ExecScript : scripts utilisateurs personnalisés.
 * - Environment : contexte local contenant des références supplémentaires.
 *
 * Variables d’instance :
 * - receiver : l’objet réel (GRect, GSpace, Class, etc.).
 * - primitives : commandes natives associées à l’objet.
 * - scripts : scripts personnalisés ajoutés dynamiquement.
 * - environment : environnement local de l’objet.
 */
public class Reference {
	private Object receiver;
	private Map<String, Command> primitives;
	private Environment environment;

	/**
	 * Constructeur
	 * -------------
	 * Initialise une nouvelle référence à partir de l’objet cible.
	 * Crée des tables de commandes et de scripts vides.
	 */
	public Reference(Object receiver) {
		this.receiver = receiver;
		this.primitives = new HashMap<String, Command>();
	}

	/**
	 * Exécute une commande à partir d’une S-expression.
	 * @param method S-expression représentant une instruction (ex: (robi setColor red))
	 * @return la référence retournée par la commande exécutée
	 * @throws RuntimeException si la commande est inconnue
	 */
	public Reference run(SNode method) {
		String commandName = method.get(1).contents();
		Command command = primitives.get(commandName);

		if (command == null) {
			throw new RuntimeException("Command not found: " + commandName);
		}

		return command.run(this, method);
	}

	/** Renvoie l’objet réel encapsulé par la référence */
	public Object getReceiver() {
		return receiver;
	}

	/** Ajoute une commande à la table des commandes natives */
	public void addCommand(String name, Command cmd) {
		primitives.put(name, cmd);
	}

	/** Définit l’environnement local associé à cette référence */
	public void setEnvironment(Environment environment) {
		this.environment = environment;
	}

	/** Récupère l’environnement local associé à cette référence */
	public Environment getEnvironment() {
		return this.environment;
	}

	/**
	 * Initialise un nouvel environnement local avec les classes de base (Rect, Oval, Image, Label).
	 * Utile lorsqu’un objet a besoin de son propre sous-contexte (ex : un conteneur graphique).
	 */
	public void initEnvironment() {
		this.environment = new Environment();

		Reference rectClassRef = new Reference(GRect.class);
		Reference ovalClassRef = new Reference(GOval.class);
		Reference imageClassRef = new Reference(GImage.class);
		Reference stringClassRef = new Reference(GString.class);

		rectClassRef.addCommand("new", new NewElement());
		ovalClassRef.addCommand("new", new NewElement());
		imageClassRef.addCommand("new", new NewImage());
		stringClassRef.addCommand("new", new NewString());

		this.environment.addReference("Rect", rectClassRef);
		this.environment.addReference("Oval", ovalClassRef);
		this.environment.addReference("Image", imageClassRef);
		this.environment.addReference("Label", stringClassRef);
	}
}
