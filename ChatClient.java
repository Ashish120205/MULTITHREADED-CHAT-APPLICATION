import java.io.*;
import java.net.*;

public class ChatClient {

    // IP address of the server (localhost means the same machine)
    private static final String SERVER_IP = "localhost";
    
    // Port number on which the server is listening
    private static final int SERVER_PORT = 12345;

    public static void main(String[] args) {
        try (
            // Connect to the chat server using specified IP and port
            Socket socket = new Socket(SERVER_IP, SERVER_PORT);

            // BufferedReader to read input from the user (keyboard)
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

            // BufferedReader to read messages sent from the server
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // PrintWriter to send messages to the server
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        ) {
            // Start a new thread to listen for incoming messages from the server
            new Thread(() -> {
                String serverMsg;
                try {
                    // Continuously read messages from server and display to user
                    while ((serverMsg = in.readLine()) != null) {
                        System.out.println(serverMsg);
                    }
                } catch (IOException e) {
                    // If server disconnects or error occurs while reading
                    System.out.println("Disconnected from server.");
                }
            }).start(); // Start the thread immediately

            // Read user input and send it to the server
            String userMsg;
            while ((userMsg = input.readLine()) != null) {
                out.println(userMsg); // Send message to server

                // If user types /exit, break the loop to disconnect
                if (userMsg.equalsIgnoreCase("/exit")) {
                    break;
                }
            }

        } catch (IOException e) {
            // If the client is unable to connect to the server
            System.out.println("Unable to connect to server.");
            e.printStackTrace(); // Print detailed error stack trace
        }
    }
}


