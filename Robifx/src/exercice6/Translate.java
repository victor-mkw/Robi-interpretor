package exercice6;


import graphicLayer.GElement;
import stree.parser.SNode;

import java.awt.*;

public class Translate implements Command {

	@Override
	public Reference run(Reference receiver, SNode method) {
		int dx = Integer.parseInt(method.get(2).contents());
        int dy = Integer.parseInt(method.get(3).contents());
        
        GElement element = (GElement) receiver.getReceiver();
        Point p = new Point(dx, dy);
        element.translate(p);
        return receiver;
	}

}
