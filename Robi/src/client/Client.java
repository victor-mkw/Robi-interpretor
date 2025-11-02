package client;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Locale;

/**
 * Classe Client minimale qui gère la communication avec le serveur
 */
public class Client {
    // Socket et flux
    private Socket socket;
    private ObjectOutputStream fluxSortie;
    private ObjectInputStream fluxEntree;
    
    // Infos client
    private String pseudo;
    private boolean connecte = false;
    
    /**
     * Constructeur
     * @param pseudo Le pseudo de l'utilisateur
     */
    public Client(String pseudo) {
        this.pseudo = pseudo;
    }
    
    /**
     * Connecte au serveur
     * @param adresse L'adresse du serveur
     * @param port Le port du serveur
     * @return true si connexion réussie
     * @throws UnknownHostException Si l'adresse est invalide
     * @throws IOException En cas d'erreur de connexion
     */
    public boolean connecter(String adresse, int port) throws UnknownHostException, IOException {
        InetAddress adresseServeur = InetAddress.getByName(adresse);
        this.socket = new Socket(adresseServeur, port);
        
        this.fluxSortie = new ObjectOutputStream(socket.getOutputStream());
        this.fluxEntree = new ObjectInputStream(socket.getInputStream());
        
        this.fluxSortie.writeObject("pseudo:" + this.pseudo);
        this.fluxSortie.flush();
        
        this.connecte = true;
        return true;
    }
    
    /**
     * Déconnecte du serveur
     * @throws IOException En cas d'erreur
     */
    public void deconnecter() throws IOException {
        if (this.connecte) {
            this.fluxSortie.writeObject("quitter");
            this.fluxSortie.flush();
            
            if (this.fluxSortie != null) this.fluxSortie.close();
            if (this.fluxEntree != null) this.fluxEntree.close();
            if (this.socket != null && !this.socket.isClosed()) this.socket.close();
            
            this.connecte = false;
        }
    }
    
    /**
     * Envoie la sélection d'un pixel
     * @param x Coordonnée X
     * @param y Coordonnée Y
     * @param r Rouge (0-1)
     * @param g Vert (0-1)
     * @param b Bleu (0-1)
     * @throws IOException En cas d'erreur
     */
    public void envoyerPixel(int x, int y, double r, double g, double b) throws IOException {
        if (this.connecte) {
            String donnees = String.format(Locale.US, "pixel:%d,%d,%s,%.6f,%.6f,%.6f,%d", 
                x, y, this.pseudo, 
                Math.max(0, Math.min(1, r)), 
                Math.max(0, Math.min(1, g)), 
                Math.max(0, Math.min(1, b)),
                System.currentTimeMillis());
            
            this.fluxSortie.writeObject(donnees);
            this.fluxSortie.flush();
        }
    }
    
    /**
     * Reçoit un message du serveur
     * @return Le message reçu
     * @throws IOException En cas d'erreur
     * @throws ClassNotFoundException Si le type d'objet est incorrect
     */
    public String recevoirMessage() throws IOException, ClassNotFoundException {
        if (this.connecte) {
            return (String) this.fluxEntree.readObject();
        }
        return null;
    }
    
    /**
     * Vérifie si connecté
     * @return true si connecté
     */
    public boolean estConnecte() {
        return this.connecte;
    }
    
    /**
     * Obtient le pseudo
     * @return Le pseudo
     */
    public String getPseudo() {
        return this.pseudo;
    }
    
    /**
     * Obtient le flux d'entrée
     * @return Le flux d'entrée
     */
    public ObjectInputStream getFluxEntree() {
        return this.fluxEntree;
    }
    
    /**
     * Obtient le flux de sortie
     * @return Le flux de sortie
     */
    public ObjectOutputStream getFluxSortie() {
        return this.fluxSortie;
    }
    
    /**
     * Obtient la socket
     * @return La socket
     */
    public Socket getSocket() {
        return this.socket;
    }
}