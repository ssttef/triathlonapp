package triathlon.server;

import com.google.gson.Gson;
import triathlon.repository.ParticipantDbRepository;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Collections;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;

public class StartServer {
    private static ParticipantDbRepository participantRepo;
    private static final Gson gson = new Gson();

    private static final Set<PrintWriter> connectedClients = Collections.synchronizedSet(new HashSet<>());

    public static void main(String[] args) {
        Properties props = new Properties();
        try {
            props.load(new FileReader("db.properties"));
            participantRepo = new ParticipantDbRepository(props);
        } catch (IOException e) {
            System.err.println("Cannot find db.properties " + e.getMessage());
            return;
        }

        int port = 55555;
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("--- TRIATHLON SERVER STARTED ON PORT " + port + " ---");

            while (true) {
                Socket clientSocket = server.accept();
                System.out.println("[INFO] New client connected: " + clientSocket.getInetAddress());

                new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }

    private static void handleClient(Socket socket) {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            connectedClients.add(out);

            String line;
            while ((line = in.readLine()) != null) {
                System.out.println("[C# REQUEST] " + line);

                if (line.equals("GET_PARTICIPANTS")) {
                    String jsonResponse = gson.toJson(participantRepo.findAll());
                    out.println(jsonResponse);
                }
                else if (line.equals("UPDATE_DATA")) {
                    System.out.println("[SERVER] Data change detected. Notifying all clients...");
                    notifyAllClients();
                }
                else if (line.startsWith("LOGIN")) {
                    out.println("true");
                }
            }
        } catch (IOException e) {
            System.out.println("[INFO] A client has disconnected.");
        } finally {
        }
    }

    private static void notifyAllClients() {
        synchronized (connectedClients) {
            for (PrintWriter client : connectedClients) {
                try {
                    client.println("REFRESH_REQUIRED");
                } catch (Exception e) {
                    System.err.println("Error notifying a client: " + e.getMessage());
                }
            }
        }
    }
}