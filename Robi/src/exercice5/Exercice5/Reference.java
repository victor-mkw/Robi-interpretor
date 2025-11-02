package exercice5.Exercice5;

import stree.parser.SNode;

import java.util.HashMap;
import java.util.Map;

/**
 * Classe Reference
 * ------------------
 * Cette classe encapsule un objet manipulé dans l’environnement (GRect, GString, GSpace, etc.).
 * Elle agit comme une interface entre les noms déclarés dans les scripts et les objets Java réels.
 * 
 * Elle permet également d’associer dynamiquement des commandes à chaque objet via une table (primitives).
 *
 * Dépendances :
 * - SNode : structure représentant une commande issue d’une S-expression.
 * - Command : interface des actions exécutables sur un objet.
 * - Environment : environnement global contenant toutes les références nommées.
 */
public class Reference {

    /** L’objet Java réel encapsulé (GElement, Class, etc.) */
    private Object receiver;

    /** Table des commandes associées à cette référence */
    private Map<String, Command> primitives;

    /** Référence à l’environnement dans lequel vit cet objet */
    private Environment environment;

    /** Getter pour la table des commandes associées */
    public Map<String, Command> getPrimitives() {
        return primitives;
    }

    /** Setter pour la table des commandes */
    public void setPrimitives(Map<String, Command> primitives) {
        this.primitives = primitives;
    }

    /**
     * Constructeur
     * @param receiver l’objet Java réel (ex : GRect, GSpace, Class<GElement>, etc.)
     */
    public Reference(Object receiver) {
        this.receiver = receiver;
        this.primitives = new HashMap<>();
    }

    /** Retourne l’objet associé à cette référence */
    public Object getReceiver() {
        return receiver;
    }

    /**
     * Associe une commande à un nom, utilisable dans les S-expressions.
     * @param name nom de la commande (ex : "setColor", "translate")
     * @param cmd  instance de la commande correspondante
     */
    public void addCommand(String name, Command cmd) {
        primitives.put(name, cmd);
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

    /** Définit l’environnement associé à cette référence */
    public void setEnvironment(Environment environment) {
        this.environment = environment;
    }

    /** Retourne l’environnement associé (peut être null) */
    public Environment getEnvironment() {
        return this.environment;
    }
}
