import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) throws IOException{
        ServerSocket serverSocket=new ServerSocket(5000);

        System.out.println("Server Started....");
        System.out.println("Waiting for client....");

        Socket socket = serverSocket.accept();
        System.out.println("Client Connected!");

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
        );
        PrintWriter writer = new PrintWriter(
                socket.getOutputStream(), true
        );

            while(true) {
                String message = reader.readLine();
                if (message == null) {
                    System.out.println("Client disconnected.");
                    break;
                }
                System.out.println("Client says:" + message);
                if(message.equalsIgnoreCase("bye")){
                    writer.println("bye");
                    break;
                }

                writer.println("Server received: " + message);
            }

        reader.close();
        writer.close();
        socket.close();
        serverSocket.close();

    }
}
