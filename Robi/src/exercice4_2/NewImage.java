package exercice4_2;

import exercice4.Command;
import exercice4.Reference;
import graphicLayer.GImage;
import stree.parser.SNode;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;

/**
 * Classe NewImage
 * ------------------
 * Cette classe implémente la commande permettant de créer une nouvelle image à partir d'un fichier image.
 * Elle est utilisée dans un environnement graphique pour manipuler dynamiquement des objets image (de type GImage).
 *
 * Dépendances :
 * - GImage (classe graphique représentant une image manipulable dans l'environnement)
 * - Reference (objet enveloppe qui permet d’associer des commandes à des objets)
 * - Command (interface que cette classe implémente)
 *
 * Comportement :
 * Cette commande prend en paramètre un chemin de fichier image, charge l’image, la transforme en GImage,
 * l'encapsule dans une référence, et y attache des commandes manipulables comme "setColor" et "translate".
 */
public class NewImage implements Command {

    /**
     * Exécute la commande pour créer une nouvelle image.
     *
     * @param receiver L'objet receveur de la commande (peut être ignoré ici car l'image est créée indépendamment).
     * @param method Le nœud S-expression représentant l’appel de commande, dont le 3e élément est le nom du fichier.
     * @return Une référence vers l'objet GImage nouvellement créé, avec des commandes attachées.
     */
    @Override
    public Reference run(Reference receiver, SNode method) {
        try {
            // Récupération du nom de fichier (3e élément de l'expression S)
            String filename = method.get(2).contents();

            // Lecture de l’image à partir du fichier
            Image image = ImageIO.read(new File(filename));

            // Création de l’objet graphique GImage à partir de l’image
            GImage gImage = new GImage(image);

            // Création d’une référence pour encapsuler l’objet GImage
            Reference ref = new Reference(gImage);

            // Attache de commandes manipulables à l’image
            ref.addCommand("setColor", new SetColor());   // Pour changer la couleur
            ref.addCommand("translate", new Translate()); // Pour déplacer l’image

            return ref;

        } catch (Exception e) {
            System.err.println("Erreur création img");
            e.printStackTrace();
            return null;
        }
    }
}
