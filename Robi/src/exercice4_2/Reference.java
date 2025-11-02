package exercice4_2;

import stree.parser.SNode;
import java.util.HashMap;
import java.util.Map;

/**
 * Classe Reference
 * ----------------
 * Sert de conteneur à un objet (receiver) en lui associant dynamiquement des commandes.
 * Permet l'exécution de commandes en fonction d'expressions SNode.
 *
 * Variables d'instance :
 * - receiver : l’objet encapsulé (ex : GImage, GString, etc.)
 * - primitives : dictionnaire de commandes associées (nom → Command)
 *
 * Dépendances :
 * - Command : interface pour les actions exécutables.
 * - SNode : représentation d'une expression syntaxique de commande.
 */
public class Reference {
    private Object receiver;
    private Map<String, Command> primitives;

    public Reference(Object receiver) {
        this.receiver = receiver;
        this.primitives = new HashMap<String, Command>();
    }

    public Object getReceiver() {
        return receiver;
    }

    public Map<String, Command> getPrimitives() {
        return primitives;
    }

    public void setPrimitives(Map<String, Command> primitives) {
        this.primitives = primitives;
    }

    /**
     * Ajoute une commande associée à un nom.
     */
    public void addCommand(String name, Command cmd) {
        primitives.put(name, cmd);
    }

    /**
     * Exécute la commande dont le nom est donné par le 2e élément du SNode.
     * 
     * @param method S-expression contenant la commande à exécuter.
     * @return la Reference résultante de l'exécution de la commande.
     */
    public Reference run(SNode method) {
        String commandName = method.get(1).contents();     // Nom de la commande
        Command command = primitives.get(commandName);     // Recherche dans le dictionnaire

        if (command == null) {
            throw new RuntimeException("Command not found: " + commandName);
        }

        return command.run(this, method);           // Exécution de la commande
    }
}
