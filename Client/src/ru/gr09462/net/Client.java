package ru.gr09462.net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public class Client {
    private Communicator communicator;

    private List<BiConsumer<MessageType, String>> listeners = new ArrayList<>();
    public void addCommandListener(BiConsumer<MessageType, String> listener) {
        listeners.add(listener);
    }
    public void removeCommandListener(BiConsumer<MessageType, String> listener) {
        listeners.remove(listener);
    }
    public Client(String host, int port) throws IOException {
        var socket = new Socket(host, port);
        communicator = new Communicator(socket);
        communicator.addDataListener(this::parseData);
    }

    public void start(){
        communicator.start();
    }

    private void parseData(String data){
        System.out.println("От сервера пришла строка: " + data);
        var cmdAndData = data.split(ProtocolConstants.COMMAND_SEPARATOR,2);
        var command = MessageType.valueOf(cmdAndData[0]);
        var additionalData = (cmdAndData.length > 1) ? cmdAndData[1]:"";
        for(var listener: listeners){
            listener.accept(command, additionalData);
        }
        System.out.println("От сервера получена команда " + command);
    }

    public void sendData(String data){
        communicator.sendData(data);
    }

    public void stop(){
        communicator.stop();
    }
}
