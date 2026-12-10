package Java.ComunicazioneSocket;

public class Main {
    public static void main(String[] args) {
//        ClientServerByte client = new ClientServerByte(Scope.CLIENT);
//        ClientServerByte server = new ClientServerByte(Scope.SERVER);

//        ClientServerReadLine client = new ClientServerReadLine(Scope.CLIENT);
//        ClientServerReadLine server = new ClientServerReadLine(Scope.SERVER);

        ClientServerLenght client = new ClientServerLenght(Scope.CLIENT);
        ClientServerLenght server = new ClientServerLenght(Scope.SERVER);


        client.start();
        server.start();

    }
}
