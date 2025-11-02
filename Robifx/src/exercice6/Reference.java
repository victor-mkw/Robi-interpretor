package exercice6;

import graphicLayer.GImage;
import graphicLayer.GOval;
import graphicLayer.GRect;
import graphicLayer.GString;
import stree.parser.SNode;

import java.util.HashMap;
import java.util.Map;

public class Reference {
    private Object receiver;
    private Map<String, Command> primitives;
    private Map<String, ExecScript> scripts;
    private Environment environment;

	public Reference(Object receiver) {
        this.receiver = receiver;
        this.primitives = new HashMap<String, Command>();
        this.scripts = new HashMap<String, ExecScript>();
    }
    
    public Reference run(SNode method) {
        String commandName = method.get(1).contents();
        Command command = primitives.get(commandName);
        
        if (command == null) {
            if (!scripts.containsKey(commandName)) {
                throw new RuntimeException("Command or script not found: " + commandName);
            } else {
                ExecScript script = scripts.get(commandName);
                return script.run(this, method);
            }
        } else {
            return command.run(this, method);
        }
    }

    public Object getReceiver() {
        return receiver;
    }

    public void addCommand(String name, Command cmd) {
        primitives.put(name, cmd);
    }

    public void setEnvironment(Environment environment) {
        this.environment = environment;
    }

    public Environment getEnvironment() {
        return this.environment;
    }

    public void initEnvironment() {
        this.environment = new Environment();

        Reference rectClassRef = new Reference(GRect.class);
        Reference ovalClassRef = new Reference(GOval.class);
        Reference imageClassRef = new Reference(GImage.class);
        Reference stringClassRef = new Reference(GString.class);

        rectClassRef.addCommand("new", new NewElement());
        ovalClassRef.addCommand("new", new NewElement());
        imageClassRef.addCommand("new", new NewImage());
        stringClassRef.addCommand("new", new NewString());

        this.environment.addReference("Rect", rectClassRef);
        this.environment.addReference("Oval", ovalClassRef);
        this.environment.addReference("Image", imageClassRef);
        this.environment.addReference("Label", stringClassRef);
    }

    public void addScript(String addScript, ExecScript script) {
        this.scripts.put(addScript, script);
    }
}