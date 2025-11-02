package exercice5.Exercice5;

import exercice5.Exercice5.Command;
import exercice5.Exercice5.Environment;
import exercice5.Exercice5.Reference;
import graphicLayer.GContainer;
import graphicLayer.GElement;
import stree.parser.SNode;

/**
 * Classe AddElement
 * -----------------
 * Commande permettant d’ajouter dynamiquement un élément graphique dans un conteneur (GContainer).
 *
 * Dépendances :
 * - Environment : permet d’accéder aux définitions des éléments à créer et de stocker les nouvelles références.
 * - GContainer : conteneur graphique pouvant accueillir des GElement.
 * - SNode : représentation de l’instruction de création.
 */
public class AddElement implements Command {
    Environment environment; // Références globales accessibles dans le script

    /**
     * Constructeur
     * @param environment Référence vers l’environnement d’exécution.
     */
    public AddElement(Environment environment) {
        this.environment = environment;
    }

    /**
     * Exécute l'ajout d’un nouvel élément dans un conteneur graphique.
     *
     * @param receiver Le conteneur (GContainer) dans lequel ajouter l’élément.
     * @param method S-expression contenant :
     *               - le nom de l’élément,
     *               - la commande de création (ex: ("NewRect" ...)).
     * @return Le conteneur après ajout.
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        try {
            String elementName = method.get(2).contents();           // Nom à donner à l’élément
            GContainer container = (GContainer) receiver.getReceiver(); // Conteneur cible
            SNode elementCreation = method.get(3);                   // S-expression de création
            String className = elementCreation.get(0).contents();    // Type d’élément à créer

            Reference classRef = environment.getReferenceByName(className); // Récupère le constructeur
            Reference newElementRef = classRef.run(elementCreation);        // Crée l’élément

            container.addElement((GElement) newElementRef.getReceiver());   // Ajoute au conteneur
            environment.addReference(elementName, newElementRef);           // Enregistre dans l’environnement
            container.repaint();                                            // Met à jour l’affichage

            return receiver;
        } catch (Exception e) {
            System.err.println("Erreur ajout elt");
            e.printStackTrace();
            return receiver;
        }
    }
}
