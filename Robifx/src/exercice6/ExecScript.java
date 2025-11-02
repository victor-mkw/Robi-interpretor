package exercice6;

import stree.parser.SNode;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ExecScript implements Command {
    List<SNode> listeExec;
    Map<String, String> attributs = new HashMap<>();
    Environment root;

    public ExecScript(List<SNode> script, String self, Environment environment) {
        this.listeExec = script;
        attributs.put("self", self);
        this.root = environment;
    }

    @Override
    public Reference run(Reference receiver, SNode method) {
        // 1 - Attributs
        Iterator<SNode> itor = listeExec.iterator();
        SNode next = itor.next();
        for (int i = 1; i < next.size(); i++) {
            attributs.put(next.get(i).contents(), method.get(i + 1).contents());
        }

        // 2 - Lignes de commandes
        Reference result = receiver;
        while(itor.hasNext()) {
            next = itor.next();

            // Remplacer les attributs
            for (int i = 0; i < next.size(); i++) {
                if (attributs.containsKey(next.get(i).contents())) {
                    next.get(i).setContents(attributs.get(next.get(i).contents()));
                }
            }

            // Si c'est une commande avec un point (self.name), on cherche la référence dans l'environnement
            if (next.size() > 0 && next.get(0).contents().contains(".")) {
                String[] parts = next.get(0).contents().split("\\.");
                if (parts.length == 2) {
                    // On récupère la référence dans l'environnement
                    Reference target = root.getReferenceByName(attributs.get(parts[1]));
                    if (target != null) {
                        result = target.run(next);
                    }
                }
            } else {
                result = receiver.run(next);
            }
        }
        return result;
    }
}