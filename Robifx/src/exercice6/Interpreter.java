package exercice6;

import stree.parser.SNode;

public class Interpreter {

	public void compute(Environment environment, SNode next) {
		String fullPath = next.get(0).contents();
		String receiverName = fullPath;
		if (fullPath.lastIndexOf(".") != -1) {
			receiverName = fullPath.substring(fullPath.lastIndexOf(".") + 1);
		}
		Environment env = getEnvironment(environment, fullPath);
		System.out.println("Receveur : " + receiverName);
		Reference receiver =  env.getReferenceByName(receiverName);
		receiver.run(next);
	}

	public Environment getEnvironment(Environment environment, String fullPath) {
		String receiverName = fullPath;
		String[] receiverNameArray;
		Environment env = environment;
		if (fullPath.contains(".")) {
			fullPath = fullPath.substring(0, fullPath.lastIndexOf("."));
			receiverNameArray = fullPath.split("\\.");
			for (String ref : env.variables.keySet()) {
				System.out.println("- " + ref);
			}


			for (String s : receiverNameArray) {
				System.out.println("Environment : " + s);
                env = env.getReferenceByName(s).getEnvironment();
            }
			for (String ref : env.variables.keySet()) {
				System.out.println("- " + ref);
			}

		}
		return env;
	}
}
