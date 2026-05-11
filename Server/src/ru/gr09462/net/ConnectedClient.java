package ru.gr09462.net;

import ru.gr09462.game.Game;
import ru.gr09462.game.State;

import java.net.NetworkInterface;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ConnectedClient {
    private final Communicator communicator;
    private static final List<ConnectedClient> clients = new ArrayList< >();
    private UserRole role = null;
    private ConnectedClient opponent = null;
    private Game game;

    public ConnectedClient(Socket socket){
        communicator = new Communicator(socket);
        synchronized (clients) {
            var opp = clients.stream()
                    .filter(c -> c.opponent == null)
                    .findFirst();
            opp.ifPresent((op)->{
                setOpponents(op);
                System.out.println("Activating game");
            });
            clients.add(this);
        }
        communicator.addDataListener(this::parseData);
    }

    private void setOpponents(ConnectedClient client){
        opponent = client;
        client.opponent = this;
        role = UserRole.O_ROLE;
        opponent.role = UserRole.X_ROLE;
        activateGame(this, opponent);
    }


    private static void activateGame(ConnectedClient c1, ConnectedClient c2){
        c1.game = new Game();
        c2.game = new Game();
        var data = MessageType.ACTIVATE.toString()
                + ProtocolConstants.COMMAND_SEPARATOR;
        c1.sendData(data);
        c2.sendData(data);
    }
    private void nextStep(ConnectedClient c1, ConnectedClient c2, String pos){
        var data = MessageType.STEP.toString()
                + ProtocolConstants.COMMAND_SEPARATOR
                + pos
                + ProtocolConstants.COMMAND_SEPARATOR
                + switch (role){
            case X_ROLE -> State.X;
            case O_ROLE -> State.O;
        };
        c1.sendData(data);
        c2.sendData(data);
    }

    public void start(){
        communicator.start();
    }

    private void sendToAll(String data){
        synchronized (clients) {
            for (var client : clients) {
                client.sendData(data);
            }
        }
    }
    public void sendData(String data){
        communicator.sendData(data);
    }

    private void parseData(String data){
        nextStep(this,opponent,data);
    }


    public void stop(){
        communicator.stop();
    }
}
