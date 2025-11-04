package org.back;

import org.back.controllers.MainProcess;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static final String privateRSAKey = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCkEw7RPQS3VKgwrH+He678xwUqRK2cOi073mPcYM7qbealv9AXqXaMK2jP6vIcxmdB872Ydr3qH2kZRG3yNcYFzMjRIHSut+KoAa3RFdlExvolCPVjLj6BEHe72kZ6tpH+lKGDLejbtP5OSdoTN7smhMpcaHpo+tWvrTnfVEDRsbr2F2WFzO087HKERKvpu7Iv2JhWWdLWmkUTbtAW83S32T5eFknAfnY8iYAeIMkDsZ5bWDjIY0z4f1gjO8Q5Ag7Ql/4bKJ26yjjS1sF5DafeWQx54lje5RDAsjixRMm7uJ4eyC0lANR21L2ioY+0D5mwbVmGaWPGOECEyhOu7t2JAgMBAAECggEAOFZO5Sulfem0opnoZDXk3OjdbikMz7LuKztuYJJhGf/IjasyIZ3Plcul/pZ2sciyVeQCeuJyzXwhk0p60gsCxqUNYzlYt1Fuoy+IZl2xL7t+0s6jq32KeriT1E3bm3Eq6hZQ6wENjrs0At+64JRnT4+TCG3bckaGrv60+2krpJRr17K1+N5pSV1wuPCSxy/KwjA8B7lXeRbwOwxypcOYGbSpVvuXsOhDSrXrS4Oyrnx49Z/i8OkYvbEDxV+VqLJePEZNFvaF9qpxt5WgajxjxNHTcUP+Er6Kxrr8SzmWVRStkRco3Ogxtuq8dz5NQZ0Sn7D5blK9wXvijW8av9WBcQKBgQDjJJ2eoO2IAhdCRBl5zL6tsXnd3d1kyynxgG8k8GxEiAFqnJvG1vViD6/36YUUaO42IPjZf8mUkeq4DnEcU0HsEw+StniUgQRbO/VUYMwUDjnOShl9D+gtRnAX1QxSWG6Ad3dxCOAkGYThIhKs01l536qAV8TpG9Gjp2Irh7KpDQKBgQC460JmqsIiSHbyUGBk9NuYP6zwDaW5M+ZCsSZCombEdi9pmLfbG1GJoqjuvwX1IOv7L3nQyW+qjuab2Eb5qrUZ/BW4Szh47VHebk8U+c3bptSw+NrlxAlxKnH3G2IHZHA69iIaomx+Rgfvrss+NRXdO593gJKGykf8yS7LwkGvbQKBgG3IFbJEf2lb8VfiyBlZPtN+UrNL9yQvGV+SvqUw2nMo9N5NQPESldjGUjtVDy/1IyTgPMYKgCghejtpJ3wUNWlfMQiszoyf6rYZvZIBksEiuwecQsNyO7oeMDEklGb8PLQ0iXMFYiewecvCBxqmr7k6xBJx2Ub9Xg5l6Qm29T/FAoGBAJHpyWZ7vV4R8hG4TKe88n4LWKm/CxK9mibr4/XWceL6IuVfBUyWHNvPByAEiW3ogWyeBLA0ErHxupQkr7SX9/k+CeF3MWNyWBR81FgH2WFGHjRa2VdOPekXBgBnkg2lOk28JCMCITvuhJqjQWqfttXwEx/Xy0ci3HTiRtOvP+dtAoGAIIkPTG+uE8WiXxeD357M8vyxkYmE05SoltesNn/Y3Jz+pIw/iLskkjEv/Z3K5XfAl3GyVNyKfNsKympO0I1t7cGMl5W2+9VZin6F26kIeDzy50PwEqiaCvPEjzi4mLScZ0QlMWqIlLGE5P12Df+cmpjqu9ZDM+Dlly67dIGpOVM=";
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    private static final int port = 5656;
    private static final int numThread = 3;
    private static ServerSocket server = null;

    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(numThread);
        try {
            server = new ServerSocket(port);
            System.out.println("Server is running on PORT " + port);
            System.out.println("Waiting for client...");
            while(true) {
                Socket socket = server.accept();
                executor.execute(new MainProcess(socket));
            }
        } catch (IOException e) {
            System.out.println("Error: Internal Server Error");
            System.out.println("StatusCode: 500");
            System.out.println("Message: " + e.getMessage());
        } finally {
            if(server!=null)
                server.close();
        }
    }
}
