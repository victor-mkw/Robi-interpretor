package Client;

import json.Message;

import java.io.*;
import java.net.Socket;

public class ClientSocket {
    private Socket socket;
    private BufferedReader input;
    private PrintWriter output;

    public ClientSocket(String host, int port) throws IOException {
        this.socket = new Socket(host, port);
        this.input = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
        this.output = new PrintWriter(this.socket.getOutputStream(), true);
    }

    public void sendMessage(String message) {
        output.println(message);
    }

    public Message receiveMessage() throws IOException {
        String receivedMessage = input.readLine();
        return Message.fromJson(receivedMessage);
    }

    public void close() throws IOException {
        input.close();
        output.close();
        socket.close();
    }
}