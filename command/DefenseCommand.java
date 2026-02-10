package torre.command;

import torre.core.Player;

public class DefenseCommand implements Command {

    private Player jogador;

    public DefenseCommand(Player jogador) {
        this.jogador = jogador;
    }

    public void execute() {
        jogador.defense();
    }
}