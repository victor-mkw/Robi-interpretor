package exercice5.Exercice5;

import graphicLayer.GImage;
import stree.parser.SNode;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;

/**
 * Classe NewImage
 * ----------------
 * Cette commande permet de créer un objet graphique `GImage` à partir d’un fichier image.
 * Elle est déclenchée depuis une S-expression du type :
 * (space add img (Image new monimage.gif))
 *
 * Dépendances :
 * - GImage : classe représentant une image affichable à l’écran.
 * - ImageIO : utilisée pour charger une image depuis un fichier.
 * - Command : interface que cette commande implémente.
 * - SNode : contient la commande à interpréter.
 */
public class NewImage implements Command {

    /**
     * Méthode run
     * -----------
     * Instancie un objet `GImage` à partir d’un fichier, puis retourne une `Reference`
     * enrichie avec des commandes (translate, setColor).
     *
     * @param receiver non utilisé ici (le type d’image n’a pas besoin d’être dynamiquement choisi).
     * @param method S-expression contenant le nom du fichier image (en 3e position).
     * @return une référence contenant le nouvel objet GImage, ou null en cas d’erreur.
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        try {
            String filename = method.get(2).contents(); // nom du fichier image

            File file = new File(filename);
            Image image = ImageIO.read(file);          // chargement de l’image

            GImage gImage = new GImage(image);         // création de l’objet graphique

            Reference ref = new Reference(gImage);     // encapsulation dans une Reference
            ref.addCommand("setColor", new SetColor());
            ref.addCommand("translate", new Translate());

            return ref;
        } catch (Exception e) {
            return null; // en cas d’erreur (fichier introuvable, format invalide, etc.)
        }
    }
}
