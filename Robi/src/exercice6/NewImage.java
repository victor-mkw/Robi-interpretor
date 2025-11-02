package exercice6;

import graphicLayer.GImage;
import stree.parser.SNode;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;

/**
 * Classe NewImage
 * -----------------
 * Commande permettant de créer un objet graphique `GImage` à partir d’un fichier image.
 * Cette commande est utilisée dans une expression comme :
 * (space add image1 (Image new monfichier.gif))
 *
 * Dépendances :
 * - GImage : classe graphique affichant une image.
 * - ImageIO : pour lire un fichier image depuis le disque.
 * - Reference : encapsule l’image pour y attacher des commandes.
 * - SetColor, Translate : commandes de base applicables à l’image.
 */
public class NewImage implements Command {

    /**
     * Méthode run
     * -----------
     * Crée une image à partir d’un fichier, encapsule l’objet graphique
     * dans une `Reference`, et y associe les commandes `setColor` et `translate`.
     *
     * @param receiver non utilisé ici (le type d’objet est fixé à GImage).
     * @param method S-expression contenant le nom du fichier image (en 3e position).
     * @return une référence vers le GImage, ou null en cas d’échec.
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        try {
            String filename = method.get(2).contents();

            File file = new File(filename);
            Image image;

            image = ImageIO.read(file); // Lecture du fichier image

            GImage gImage = new GImage(image); // Création de l’objet graphique

            Reference ref = new Reference(gImage); // Encapsulation

            // Commandes disponibles sur l’image
            ref.addCommand("setColor", new SetColor());
            ref.addCommand("translate", new Translate());

            return ref;
        } catch (Exception e) {
            return null;
        }
    }
}
