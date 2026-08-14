import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException{
        Socket socket=new Socket("localhost", 5000);

        System.out.println("Connected to Server!");

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your message");
        String s="";
        PrintWriter writer = new PrintWriter(
                socket.getOutputStream(),true
        );
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
        );
        while(true) {
            s = sc.nextLine();
            writer.println(s);
            if(s.equalsIgnoreCase("bye")){
                break;
            }
            String response = reader.readLine();
            System.out.println(response);
        }

        reader.close();
        writer.close();
        socket.close();
        sc.close();
    }
}
