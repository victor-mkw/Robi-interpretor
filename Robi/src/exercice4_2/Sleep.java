package exercice4_2;

import exercice4.Command;
import exercice4.Reference;
import stree.parser.SNode;
import tools.Tools;

/**
 * Classe Sleep
 * ------------
 * Commande permettant de suspendre temporairement l'exécution.
 *
 * Dépendances :
 * - Tools.sleep(int) : méthode utilitaire bloquant l'exécution pendant un nombre de millisecondes.
 */
public class Sleep implements Command {

    /**
     * Suspend l'exécution pendant la durée indiquée (en millisecondes).
     *
     * @param receiver Reference courante (non modifiée ici).
     * @param method S-expression dont le 3e élément est un entier représentant la durée.
     * @return La même référence, inchangée après la pause.
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        Tools.sleep(Integer.parseInt(method.get(2).contents()));
        return receiver;
    }
}
