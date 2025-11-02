package exercice4_2;

import exercice4.Command;
import exercice4.Environment;
import exercice4.Reference;
import graphicLayer.GContainer;
import graphicLayer.GElement;
import stree.parser.SNode;

/**
 * Classe DelElement
 * -----------------
 * Commande permettant de supprimer un élément graphique d’un conteneur (GContainer).
 *
 * Dépendances :
 * - Environment : utilisé pour retrouver l’élément à supprimer par son nom.
 * - GContainer : conteneur graphique d’où retirer l’élément.
 * - GElement : élément graphique à supprimer.
 */
public class DelElement implements Command {
    public Environment environment;

    /**
     * @param environment Référence vers l’environnement global contenant les objets nommés.
     */
    public DelElement(Environment environment) {
        this.environment = environment;
    }

    /**
     * Supprime un élément du conteneur.
     *
     * @param receiver Conteneur graphique (GContainer).
     * @param method S-expression contenant le nom de l’élément à supprimer (en 3e position).
     * @return Le conteneur mis à jour.
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        try {
            String elementName = method.get(2).contents();                    // Nom de l'élément à supprimer
            GContainer container = (GContainer) receiver.getReceiver();      // Conteneur d’origine
            Reference elementRef = environment.getReferenceByName(elementName); // Récupère l’objet à supprimer

            if (elementRef == null) {
                System.err.println("Element not found: " + elementName);
                return receiver;
            }

            GElement element = (GElement) elementRef.getReceiver();          // Récupère l’élément graphique
            container.removeElement(element);                                // Supprime du conteneur
            container.repaint();                                             // Met à jour l'affichage

            return receiver;
        } catch (Exception e) {
            System.err.println("Pas d'elt trouvé");
            e.printStackTrace();
            return receiver;
        }
    }
}
