package ru.gr09462.net;

import java.net.NetworkInterface;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ConnectedClient {
    private Communicator communicator;
    private static final List<ConnectedClient> clients = new ArrayList< >();

    public ConnectedClient(Socket socket){
        communicator = new Communicator(socket);
        clients.add(this);
        communicator.addDataListener(this::parseData);
    }
    public void start(){
        communicator.start();
    }

    private void sendToAll(String data){
        for(var client: clients ){
            client.sendData(data);
        }
    }
    public void sendData(String data){
        communicator.sendData(data);
    }

    private void parseData(String data){
        System.out.println("Клиент прислал: " + data);
        sendToAll(data);
    }

    public void stop(){
        communicator.stop();
    }
}
