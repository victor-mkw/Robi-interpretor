package exercice6;

public class Exemple1 {
    /** Redimensionne le space puis y ajoute un robi,
     *  le robi est redimensionné, on ajoute un robi dans son environnement qu'on affiche en rouge
     *  On doit voir un rectangle bleu en (20, 20) avec un plus petit rectangle
     *  rouge en (0, 0) coordonnées locales au robi environnement
     *
     */

    String script = "(space setDim 200 200)(space add robi (Rect new))(space.robi setDim 100 100)" +
            "(space.robi add robi (Rect new))(space.robi.robi setColor red)(space.robi translate 20 20)";

    public  void launch() {
        Exercice6 exo = new Exercice6(true);
        exo.oneShot(script);
    }

    public static void main(String[] args) {
        new Exemple1().launch();
    }
}
