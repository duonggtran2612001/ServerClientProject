package org.back;

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Base64;

import org.back.cipherlock.AESCipher;
import org.back.cipherlock.RSACipher;

import static org.back.Main.ANSI_RED;
import static org.back.Main.ANSI_RESET;

public class ConsoleApp {
    private static final String host = "localhost";
    private static final int port = 5656;
    private static Socket socket;
    private static BufferedReader inStream;
    private static BufferedWriter outStream;
    private static BufferedReader stdIn;
    private static RSACipher rsa = new RSACipher();
    private static AESCipher aes = new AESCipher();

    public static void main(String[] args) throws Exception {
        try {
            socket = new Socket(host, port);
            inStream = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            outStream = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            stdIn = new BufferedReader(new InputStreamReader(System.in));

            String input, base64RSAPublicKey;
            //Receiver RSA public key under Base64 string
            base64RSAPublicKey = inStream.readLine();
            //rsa.setPublicKey(base64RSAPublicKey);
            //Generate AES key
            //input = Base64.getEncoder().encodeToString(aes.keyGen().getEncoded());
            //System.out.println("Origin aes key: " + input);
            //Encode AES key with RSA public key then send it to server
            //byte[] data = rsa.encrypt(input);
            //input = Base64.getEncoder().encodeToString(data);
            //System.out.println("Encrypted aes key using rsa public key: " + input);
            //outStream.write(input + "\n");
            //outStream.flush();

            //Begin send data after send encrypted AES key to server
//            while (true) {
//                System.out.print("Enter Data: ");
//                input = stdIn.readLine();
//                outStream.write(input + "\n");
//                outStream.flush();
//                if (input.equalsIgnoreCase("exit")) break;
//
//                String res = inStream.readLine();
//                System.out.println("Response from Server:\n");
//                while(!res.equals("-END-")) {
//                    JSONObject obj = new JSONObject(res);
//                    System.out.println(obj.toString(1));
//                    res = inStream.readLine();
//                }
//                System.out.println();
//            }
        } catch (UnknownHostException e) {
            System.out.println(ANSI_RED + "Error: Internal Server Error");
            System.out.println("StatusCode: 500");
            System.out.println("Message: Server not found" + ANSI_RESET);
        } catch (IOException e) {
            String error = e.toString();
            System.out.println(ANSI_RED + "Error: Internal Server Error\nStatus: 500\nMessage: " + error + ANSI_RESET);
        } finally {
            stdIn.close();
            inStream.close();
            outStream.close();
            socket.close();
            System.out.println("Client is closed");
        }
    }
}