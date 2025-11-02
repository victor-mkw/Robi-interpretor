package exercice6;

public class Exemple2 {
    /** Redimensionne le space puis y ajoute un Rect nommé robi qui est par la suite redimensionné.
     *  On ajoute ensuite le script suivant à robi :
     *   - Ajout d'un Oval
     *   - Changement de couleur
     *   - Translation
     *  On exécute ce script avec les valeur suivante :
     *   - name = momo
     *   - c = yellow
     *   - x = 30
     *   - y = 40
     *
     *  On doit voir un rectangle bleu en (0,0) avec un petit oval déplacé en (30, 40)
     *  coordonées locales au robi environnement
     *
     */

    String script = "(space setDim 200 200)(space add robi (Rect new))(space.robi setDim 100 100)" +
            "(space.robi addScript addOval ((self name c x y) (self add name (Oval new)) (self.name setColor c) (self.name translate x y)))" +
            "(space.robi addOval momo yellow 30 40)";

    public  void launch() {
        Exercice6 exo = new Exercice6(true);
        exo.oneShot(script);
    }

    public static void main(String[] args) {
        new Exemple2().launch();
    }
}
