package exercice6;


import graphicLayer.GBounded;
import graphicLayer.GSpace;
import stree.parser.SNode;

import java.awt.*;

public class SetDim implements Command {

	@Override
	public Reference run(Reference receiver, SNode method) {
		int width = Integer.parseInt(method.get(2).contents());
        int height = Integer.parseInt(method.get(3).contents());

        Object receiverObj = receiver.getReceiver();
        
        if (receiverObj instanceof GBounded) {
            GBounded element = (GBounded) receiverObj;
            Dimension dim = new Dimension(width, height);
            element.setDimension(dim);
        } else if (receiverObj instanceof GSpace){
            GSpace element = (GSpace) receiverObj;
            Dimension d = new Dimension(width, height);
            element.changeWindowSize(d);
        }else {
            System.err.println("Erreur avec le type de l'objet");
        }

        return receiver;
	}

}
