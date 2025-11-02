package ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Classe principale du client Robi.
 * Cette classe est responsable du démarrage de l'interface utilisateur
 * et du chargement du fichier FXML associé.
 */
public class RobiClient extends Application {
    /**
     * Méthode appelée lors du démarrage de l'application JavaFX.
     * Elle charge le fichier FXML, configure le contrôleur,
     * initialise la scène et affiche la fenêtre principale.
     *
     * @param primaryStage La scène principale de l'application
     * @throws Exception Si une erreur survient lors du chargement du fichier FXML
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("RobiClient.fxml"));
        Parent root = loader.load();
        
        RobiController controller = loader.getController();
        controller.setStage(primaryStage);
        
        primaryStage.setTitle("Client Robi");
        primaryStage.setScene(new Scene(root, 800, 600));
        primaryStage.show();
    }

    /**
     * Point d'entrée principal de l'application.
     * Appelle la méthode launch() pour démarrer l'application JavaFX.
     *
     * @param args Arguments de ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        launch(args);
    }
}