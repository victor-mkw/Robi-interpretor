package exercice6;

import graphicLayer.GElement;
import graphicLayer.GSpace;
import stree.parser.SNode;
import tools.Tools;

import java.awt.*;

public class SetColor implements Command {

    @Override
    public Reference run(Reference receiver, SNode method) {
        Color c = Tools.getColorByName(method.get(2).contents());
        Object receiverObj = receiver.getReceiver();
        
        if (receiverObj instanceof GElement) {
            ((GElement) receiverObj).setColor(c);
        } else if (receiverObj instanceof GSpace) {
            ((GSpace) receiverObj).setBackground(c);
        }
        
        return receiver;
    }
}