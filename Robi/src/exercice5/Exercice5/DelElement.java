package exercice5.Exercice5;

import graphicLayer.GContainer;
import graphicLayer.GElement;
import stree.parser.SNode;

/**
 * Classe DelElement
 * -----------------
 * Commande permettant de supprimer un élément graphique d’un conteneur (GContainer)
 * et de retirer sa référence de l’environnement.
 *
 * Dépendances :
 * - Environment : pour retrouver et supprimer les références.
 * - GContainer : conteneur graphique (ex : GSpace).
 * - GElement : élément graphique à supprimer.
 */
public class DelElement implements Command {
    public Environment environment;

    /**
     * Constructeur
     * @param environment l’environnement global contenant les références nommées.
     */
    public DelElement(Environment environment) {
        this.environment = environment;
    }

    /**
     * Supprime un élément du conteneur et l’efface de l’environnement.
     *
     * @param receiver Conteneur graphique d’où supprimer l’élément.
     * @param method S-expression contenant le nom de l’élément à retirer.
     * @return Le conteneur mis à jour (inchangé s’il y a une erreur).
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        try {
            String elementName = method.get(2).contents();
            String elementDotName = method.get(0).contents() + "." + elementName;

            GContainer container = (GContainer) receiver.getReceiver();
            Reference elementRef = environment.getReferenceByName(elementName);
            Reference elementDotRef = environment.getReferenceByName(elementDotName);

            if (elementRef == null || elementDotRef == null) {
                System.err.println("Element not found: " + elementName);
                return receiver;
            }

            GElement element = (GElement) elementRef.getReceiver();
            GElement elementDot = (GElement) elementDotRef.getReceiver();

            container.removeElement(element);
            container.removeElement(elementDot);

            environment.removeReference(elementName);
            environment.removeReference(elementDotName);

            container.repaint();
            return receiver;
        } catch (Exception e) {
            System.err.println("Pas d'elt trouvé");
            e.printStackTrace();
            return receiver;
        }
    }

    /** Fonction incomplète : prévue pour un traitement récursif éventuel. */
    public int delReferences(GElement element) {
        return 0;
    }
}
