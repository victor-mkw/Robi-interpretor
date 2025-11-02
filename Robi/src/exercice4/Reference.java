package exercice4;

import java.util.HashMap;
import java.util.Map;
import stree.parser.SNode;

/**
 * Classe Reference
 * ----------------
 * Sert de liaison entre un objet (receiver) et un ensemble de commandes (primitives).
 * Chaque objet manipulé dans le langage est encapsulé dans une Reference, ce qui permet
 * d'exécuter dynamiquement des commandes en fonction d'expressions SNode.
 *
 * Dépendances :
 * - Command : interface des actions pouvant être appliquées à l’objet.
 * - SNode : structure représentant une commande sous forme d’arbre syntaxique.
 */
public class Reference {
    private Object receiver;
    private Map<String, Command> primitives;

    /**
     * Constructeur : crée une référence avec un objet cible et une table vide de commandes.
     *
     * @param receiver L’objet à encapsuler (ex: GImage, GString...).
     */
    public Reference(Object receiver) {
        this.receiver = receiver;
        this.primitives = new HashMap<String, Command>();
    }

    /**
     * @return L’objet contenu dans cette référence.
     */
    public Object getReceiver() {
        return receiver;
    }

    /**
     * Ajoute une commande accessible par nom.
     *
     * @param name Nom de la commande (clé).
     * @param cmd L’implémentation à associer.
     */
    public void addCommand(String name, Command cmd) {
        primitives.put(name, cmd);
    }

    /**
     * Recherche et exécute une commande définie pour ce receiver à partir d’une S-expression.
     *
     * @param method S-expression contenant le nom et les arguments de la commande.
     * @return Une nouvelle référence ou la même, selon la commande exécutée.
     */
    public Reference run(SNode method) {
        String commandName = method.get(1).contents();
        Command command = primitives.get(commandName);

        if (command == null) {
            throw new RuntimeException("Command not found: " + commandName);
        }

        return command.run(this, method);
    }
}
