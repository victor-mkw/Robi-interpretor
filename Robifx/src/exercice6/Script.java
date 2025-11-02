package exercice6;

import stree.parser.SNode;

import java.util.ArrayList;
import java.util.List;

public class Script implements Command {
    private Environment environment;

    public Script(Environment environment) {
        this.environment = environment;
    }

    @Override
    public Reference run(Reference receiver, SNode method) {
        try {
            String scriptName = method.get(2).contents();
            SNode scriptNode = method.get(3);

            if (scriptNode == null) {
                throw new RuntimeException("Script body cannot be null");
            }

            Command cmd = new Command() {
                @Override
                public Reference run(Reference receiver, SNode callMethod) {
                    // Créer la liste des instructions du script
                    List<SNode> scriptInstructions = new ArrayList<>();
                    for (int i = 0; i < scriptNode.size(); i++) {
                        scriptInstructions.add(scriptNode.get(i));
                    }

                    // On s'assure d'utiliser l'environnement du receiver
                    Environment currentEnv = receiver.getEnvironment();
                    if (currentEnv == null) {
                        currentEnv = environment;
                    }

                    ExecScript execScript = new ExecScript(scriptInstructions, "self", currentEnv);
                    return execScript.run(receiver, callMethod);
                }
            };

            receiver.addCommand(scriptName, cmd);
            return receiver;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
