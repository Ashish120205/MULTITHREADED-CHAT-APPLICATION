# MULTITHREADED-CHAT-APPLICATION

*COMPANY*: CODETECH IT SOLUTIONS

*NAME*: ASHISH KUMAR

*INTERN ID*: CT04DH1575

*DOMAIN*: JAVA PROGRAMMING 

*DURATION*: 4 WEEKS

*MENTOR*: NEELA SANTHOSH KUMAR

**DESCRIPTION OF TASK** :
      This Java-based chat application demonstrates the implementation of a basic client-server communication system using core networking libraries. It comprises two main components: the ChatServer and the ChatClient. These components interact via TCP sockets and enable real-time messaging between multiple users connected to the same server. The project helps in understanding socket programming, multithreading, and stream-based input/output handling in Java. It is a practical demonstration of how client-server models operate in real-time chat systems like messengers and chat rooms.

The ChatServer plays a central role in accepting and managing client connections. It uses a ServerSocket to listen on port 12345, and every time a client connects, it creates a new thread by instantiating a ClientHandler object. This threaded approach ensures that the server can handle multiple clients simultaneously without blocking other connections.

Key functionalities of the ChatServer:
Listens for incoming client connections using ServerSocket.
For every new client, it creates a ClientHandler that runs on a separate thread.
Maintains a synchronized set (HashSet) of active clients for broadcasting messages.
Prompts new users for a username and notifies all connected clients when someone joins or leaves.
Uses BufferedReader and PrintWriter for efficient message exchange.

On the other side, the ChatClient connects to the server using a socket directed at localhost and the same port. It sets up input and output streams to send and receive messages. It listens for messages from the server in a dedicated thread, ensuring that server messages are displayed even while the user is typing.

Key features of the ChatClient:
Connects to the server via Socket using the predefined IP and port.
Reads user input from the console using BufferedReader.
Starts a new thread to continuously receive and display messages from the server.
Sends user-typed messages to the server using PrintWriter.
Gracefully exits when the user types /exit.

The application’s flow is simple yet powerful:
A user starts the server.
Multiple clients can then connect, each providing a name when prompted.
Messages from any user are instantly broadcasted to all others.
If a user disconnects or types /exit, the server notifies the remaining users.

Exception handling is also robust in this project. Both client and server wrap socket operations in try-catch blocks to manage disconnections, stream errors, or connection failures gracefully. The use of multithreading ensures that neither the client nor the server hangs while waiting for messages or connections.
This chat application is perfect for learning real-time network programming.


**OUTPUT**
<img width="1021" height="455" alt="Image" src="https://github.com/user-attachments/assets/50f2bfa4-630a-4837-b43e-b193efe6ff01" />

<img width="1640" height="595" alt="Image" src="https://github.com/user-attachments/assets/b6056cb3-71fd-4cca-afa2-b61c359ddab0" />
