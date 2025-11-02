package ui;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import json.Message;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import Client.ClientSocket;

/**
 * Contrôleur principal de l'interface utilisateur du client Robi.
 * Cette classe gère les interactions avec l'interface graphique et
 * la communication avec le serveur via une connexion socket.
 */
public class RobiController {

    /** Zone de texte pour saisir le code */
    @FXML
    private TextArea codeTextArea;
    /** Zone de texte pour afficher le code exécuté */
    @FXML
    private TextArea executedCodeTextArea;
    /** Composant pour afficher l'image résultante */
    @FXML
    private ImageView resultImageView;
    /** Bouton pour activer/désactiver le mode pas à pas */
    @FXML
    private ToggleButton stepByStepToggle;

    /** Référence à la fenêtre principale */
    private Stage stage;
    /** Client socket pour la communication avec le serveur */
    private ClientSocket clientSocket;
    /** Variable stockant le code courant */
    String code;

    /**
     * Configure la fenêtre principale et initialise la connexion socket.
     *
     * @param stage La fenêtre principale de l'application
     */
    public void setStage(Stage stage) {
        this.stage = stage;
        initializeClientSocket();
    }

    /**
     * Initialise la connexion socket avec le serveur.
     * Tente d'établir une connexion sur localhost au port 8000.
     */
    private void initializeClientSocket() {
        try {
            clientSocket = new ClientSocket("localhost", 8000);
            showInfo("Connexion Serveur", "Connecté au serveur avec succès !");
        } catch (IOException e) {
            showError("Erreur Connexion Serveur", "Impossible de se connecter au serveur : " + e.getMessage());
        }
    }

    /**
     * Charge un fichier de code dans l'éditeur via un sélecteur de fichier.
     * Méthode appelée lors du clic sur le bouton de chargement de fichier.
     */
    @FXML
    private void loadFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Ouvrir un fichier de code ROBI");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Fichiers texte", "*.txt", "*.robi")
        );

        File selectedFile = fileChooser.showOpenDialog(stage);
        if (selectedFile != null) {
            try {
                String content = Files.readString(selectedFile.toPath());
                codeTextArea.setText(content);
                showInfo("Chargement Fichier", "Le fichier a été chargé avec succès !");
            } catch (IOException e) {
                showError("Erreur Lecture Fichier", "Erreur lors de la lecture du fichier : " + e.getMessage());
            }
        }
    }

    /**
     * Envoie le code saisi au serveur pour chargement.
     * Méthode appelée lors du clic sur le bouton d'envoi.
     */
    @FXML
    private void sendToServer() {
        code = codeTextArea.getText().replaceAll("\n", "  ");

        if (clientSocket == null) {
            showError("Erreur Réseau", "Vous n'êtes pas connecté au serveur.");
            return;
        }

        try {
            Message command = new Message("LOAD", code);
            String json = Message.toJson(command);
            clientSocket.sendMessage(json);

            Message response = clientSocket.receiveMessage();

            if(response.getType().equals("RESPONSE")) {
                executedCodeTextArea.setText(response.getMess());
            }

            showInfo("Code Envoyé", "Le code a été envoyé au serveur avec succès !");
        } catch (Exception e) {
            showError("Erreur d'Envoi", "Impossible d'envoyer le code au serveur : " + e.getMessage());
        }
    }

    /**
     * Exécute le code chargé sur le serveur.
     * Utilise le mode pas à pas si le toggle correspondant est activé.
     *
     * @throws IOException Si une erreur de communication se produit
     */
    @FXML
    private void execute() throws IOException {
        if (clientSocket == null) {
            showError("Erreur Réseau", "Vous n'êtes pas connecté au serveur.");
            return;
        }

        if (stepByStepToggle.isSelected()) {
            executeAll("STEP");
        } else {
            executeAll("EXECUTE");
        }
    }

    /**
     * Exécute le code sur le serveur selon le mode spécifié.
     * Reçoit et affiche les résultats textuels et l'image générée.
     *
     * @param type Type d'exécution ("STEP" pour pas à pas, "EXECUTE" pour exécution complète)
     * @throws IOException Si une erreur de communication se produit
     */
    private void executeAll(String type) throws IOException {

        Message executeCommand = new Message(type, null);
        String json = Message.toJson(executeCommand);

        clientSocket.sendMessage(json);
        Message response1 = clientSocket.receiveMessage();
        if(response1.getType().equals("RESPONSE")) {
            executedCodeTextArea.setText(response1.getMess());
        }

        Message response2 = clientSocket.receiveMessage();

        if(response2.getType().equals("SPACE_IMAGE")) {
            byte[] imageBytes = java.util.Base64.getDecoder().decode(response2.getMess());
            Image image = new Image(new java.io.ByteArrayInputStream(imageBytes));
            resultImageView.setImage(image);
        }
    }

    /**
     * Ferme la connexion avec le serveur.
     * Cette méthode doit être appelée avant la fermeture de l'application.
     */
    public void close() {
        try {
            if (clientSocket != null) {
                clientSocket.close();
            }
        } catch (IOException e) {
            showError("Erreur Fermeture", "Impossible de fermer la connexion correctement : " + e.getMessage());
        }
    }

    /**
     * Affiche une boîte de dialogue d'erreur.
     *
     * @param titre Titre de la boîte de dialogue
     * @param message Message d'erreur à afficher
     */
    private void showError(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(titre);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Affiche une boîte de dialogue d'information.
     *
     * @param titre Titre de la boîte de dialogue
     * @param message Message d'information à afficher
     */
    private void showInfo(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(titre);
        alert.setContentText(message);
        alert.showAndWait();
    }
}