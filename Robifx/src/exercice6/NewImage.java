package exercice6;

import graphicLayer.GImage;
import stree.parser.SNode;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;

public class NewImage implements Command {

    @Override
    public Reference run(Reference receiver, SNode method) {
        try {
            String filename = method.get(2).contents();
            
            File file = new File(filename);
            
            Image image;
            
            
            image = ImageIO.read(file);
            
            
            GImage gImage = new GImage(image);
            
            Reference ref = new Reference(gImage);
            ref.addCommand("setColor", new SetColor());
            ref.addCommand("translate", new Translate());
            
            return ref;
        } catch (Exception e) {
            return null;
        }
    }
}