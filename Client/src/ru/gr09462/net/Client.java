package ru.gr09462.net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    private Communicator communicator;
    public Client(String host, int port) throws IOException {
        var socket = new Socket(host, port);
        communicator = new Communicator(socket);
        communicator.addDataListener(this::parseData);
    }

    public void start(){
        communicator.start();
    }

    private void parseData(String data){

    }

    public void sendData(String data){
        communicator.sendData(data);
    }

    public void stop(){
        communicator.stop();
    }
}
