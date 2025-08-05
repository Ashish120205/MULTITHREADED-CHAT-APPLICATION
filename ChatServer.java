import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {

    // Port number on which the server will listen for client connections
    private static final int PORT = 12345;

    // A thread-safe set to keep track of all connected clients
    private static Set<ClientHandler> clientHandlers = Collections.synchronizedSet(new HashSet<>());

    public static void main(String[] args) {
        System.out.println("Server started. Waiting for clients...");

        // Create a ServerSocket to accept client connections
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                // Accept an incoming client connection
                Socket socket = serverSocket.accept();
                System.out.println("New client connected: " + socket);

                // Create a new handler for the connected client
                ClientHandler handler = new ClientHandler(socket);

                // Add the new handler to the set of active clients
                clientHandlers.add(handler);

                // Start the handler in a new thread so server can handle multiple clients
                new Thread(handler).start();
            }
        } catch (IOException e) {
            e.printStackTrace(); // Print error if the server socket fails
        }
    }

    // Inner class to handle each client connection separately
    static class ClientHandler implements Runnable {
        private Socket socket;                // Socket for communication with the client
        private BufferedReader in;            // To read messages from the client
        private PrintWriter out;              // To send messages to the client
        private String name;                  // Name of the client

        // Constructor: sets up I/O streams and gets the client's name
        public ClientHandler(Socket socket) {
            this.socket = socket;
            try {
                in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(socket.getOutputStream(), true);

                // Prompt client for their name and read it
                out.println("Enter your name: ");
                name = in.readLine();

                // Notify all other users that this user has joined
                broadcast(name + " has joined the chat.");
            } catch (IOException e) {
                e.printStackTrace(); // Print if I/O error occurs during setup
            }
        }

        // Thread run method - listens for messages from the client
        public void run() {
            String msg;
            try {
                while ((msg = in.readLine()) != null) {
                    // If client types /exit, they want to disconnect
                    if (msg.equalsIgnoreCase("/exit")) {
                        break;
                    }

                    // Broadcast received message to all connected clients
                    broadcast(name + ": " + msg);
                }
            } catch (IOException e) {
                System.out.println(name + " disconnected."); // Handle disconnection
            } finally {
                try {
                    // Clean up resources and notify others that user left
                    socket.close();
                    clientHandlers.remove(this);
                    broadcast(name + " has left the chat.");
                } catch (IOException e) {
                    e.printStackTrace(); // Print if socket closing fails
                }
            }
        }

        // Sends a message to all connected clients
        private void broadcast(String message) {
            synchronized (clientHandlers) {
                for (ClientHandler client : clientHandlers) {
                    client.out.println(message);
                }
            }
        }
    }
}


