package serveur;

import exercice6.Exercice6;
import json.Message;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Serveur pour l'application Robi.
 * Cette classe implémente un serveur socket qui reçoit les commandes du client,
 * les exécute via la classe Exercice6 et renvoie les résultats.
 */
public class RobiServeur {

    /** Port d'écoute du serveur */
    private int port;
    /** Instance de l'exercice 6 qui exécute les commandes Robi */
    Exercice6 exercice6 = new Exercice6();
    /** Socket du serveur */
    ServerSocket serverSocket;
    /** Socket du client connecté */
    Socket clientSocket;
    /** Stockage temporaire de la commande reçue */
    String commande_tempo;
    /** Flux d'entrée pour recevoir les données du client */
    BufferedReader in;
    /** Flux de sortie pour envoyer des données au client */
    PrintWriter out;
    /** Indice pour l'exécution pas à pas */
    int indiceStep = 0;

    /**
     * Constructeur du serveur Robi.
     *
     * @param port Le port sur lequel le serveur va écouter
     */
    public RobiServeur(int port) {
        this.port = port;
    }

    /**
     * Démarre le serveur et attend une connexion client.
     * Une fois la connexion établie, transfère le contrôle à handleClient.
     */
    public void start() {
        try {
            serverSocket = new ServerSocket(port);
            System.out.println("RobiServeur démarre sur le port " + port + "...");

            clientSocket = serverSocket.accept();
            System.out.println("Client connecté : " + clientSocket.getInetAddress());

            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            out = new PrintWriter(clientSocket.getOutputStream(), true);

            handleClient();
        } catch (IOException e) {
            System.err.println("Erreur du serveur : " + e.getMessage());
        }
    }

    /**
     * Gère la communication avec le client connecté.
     * Reçoit et traite les messages JSON envoyés par le client.
     * Les types de messages pris en charge sont :
     * - LOAD : sauvegarde la commande
     * - EXECUTE : exécute la commande complète
     * - STEP : exécute la commande étape par étape
     */
    private void handleClient() {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)
        ) {
            while(true) {
                try {
                    String receivedJson = in.readLine();
                    if (receivedJson == null) {
                        System.out.println("Le client s'est déconnecté.");
                        break;
                    }

                    System.out.println("JSON reçu du client : " + receivedJson);

                    // Vérifier si le JSON reçu est bien formaté
                    if (!receivedJson.startsWith("{") || !receivedJson.endsWith("}")) {
                        System.err.println("Format JSON invalide : " + receivedJson);
                        continue;
                    }

                    try {
                        Message receivedMessage = Message.fromJson(receivedJson);
                        String responseMessage = null;
                        String space_img = null;
                        System.out.println("Message désérialisé - Type : " + receivedMessage.getType() + ", Mess : " + receivedMessage.getMess());

                        if(receivedMessage.getType().equals("LOAD")) {
                            commande_tempo = receivedMessage.getMess();
                            responseMessage = "Sauvegarde effectuée";
                            indiceStep = 0;
                        } else {
                            if(receivedMessage.getType().equals("EXECUTE")) {
                                exercice6.mainLoop(commande_tempo);
                                responseMessage = commande_tempo;
                                indiceStep = 0;
                            }
                            if(receivedMessage.getType().equals("STEP")) {
                                String[] commandesArray = commande_tempo.split(" {2}");

                                if (indiceStep < commandesArray.length) {
                                    responseMessage = commandesArray[indiceStep];
                                    exercice6.mainLoop(commandesArray[indiceStep]);
                                    space_img = exercice6.getSpaceImage();
                                    indiceStep++;
                                } else {
                                    indiceStep = 0;
                                    responseMessage = "Toutes les étapes ont été exécutées";
                                }
                            }
                            space_img = exercice6.getSpaceImage();
                        }

                        Message response = new Message("RESPONSE", responseMessage);
                        String json = Message.toJson(response);
                        out.println(json);

                        if (space_img != null) {
                            Message space_message = new Message("SPACE_IMAGE", space_img);
                            String space_json = Message.toJson(space_message);
                            out.println(space_json);
                        }


                    } catch (Exception e) {
                        System.err.println("Erreur de désérialisation du message : " + e.getMessage());
                    }

                } catch (IOException e) {
                    System.err.println("Erreur avec le client : " + e.getMessage());
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de l'initialisation des flux : " + e.getMessage());
        }
    }

    /**
     * Point d'entrée principal du serveur.
     * Crée et démarre une instance du serveur sur le port 8000.
     *
     * @param args Arguments de ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        RobiServeur server = new RobiServeur(8000);
        server.start();
    }
}