import ru.gr09462.game.Board;
import ru.gr09462.game.State;
import ru.gr09462.net.Client;
import ru.gr09462.net.MessageType;
import ru.gr09462.net.ProtocolConstants;
import ru.gr09462.ui.GameWindow;

private final Board board = new Board();
GameWindow ui = new GameWindow(board);
void selectCommand(MessageType cmd, String data){
    switch (cmd){
        case ACTIVATE -> board.activate(true);
        case STEP -> {
            var parsed=data.split(ProtocolConstants.COMMAND_SEPARATOR,3);
            if (parsed.length==3){
                var row=Integer.parseInt(parsed[0]);
                var col=Integer.parseInt(parsed[1]);
                var state= State.valueOf(parsed[2]);
                board.setCellState(row,col,state);
            }
        }
    }
}

void main() {
    try {
        board.addUpdateListener(ui::updateButtons);
        board.addActivateListener(ui::activateButtons);
        var client = new Client("localhost", 9462);
        client.addCommandListener(this::selectCommand);
        ui.addCommandListener((r,c)->{
            client.sendData(r+ProtocolConstants.COMMAND_SEPARATOR+c);
        });
        ui.setVisible(true);
        client.start();
    } catch (IOException e) {
        System.out.println("Ошибка подключения");
        System.out.println(e.getMessage());
    }
}