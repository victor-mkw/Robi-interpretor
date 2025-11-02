package exercice4;

import java.util.HashMap;

/**
 * Classe Environment
 * ------------------
 * Gère l’environnement d’exécution du script en associant des noms à des objets (Reference).
 * Sert de mémoire partagée permettant d’accéder aux objets nommés dans les commandes.
 *
 * Variables d’instance :
 * - variables : table de hachage nom → Reference
 *
 * Dépendances :
 * - Reference : objet manipulable dans le système (élément graphique ou autre).
 */
public class Environment {
    HashMap<String, Reference> variables;

    /**
     * Constructeur : initialise l’environnement vide.
     */
    public Environment() {
        variables = new HashMap<String, Reference>();
    }

    /**
     * Récupère une référence à partir de son nom.
     *
     * @param receiverName Nom de l’objet dans l’environnement.
     * @return L’objet Reference correspondant, ou null si absent.
     */
    public Reference getReferenceByName(String receiverName) {
        return variables.get(receiverName);
    }

    /**
     * Ajoute ou remplace une référence nommée dans l’environnement.
     *
     * @param string Nom de la variable.
     * @param spaceRef Référence associée à ce nom.
     */
    public void addReference(String string, Reference spaceRef) {
        variables.put(string, spaceRef);
    } 
}
