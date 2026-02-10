package torre.command;

import torre.core.Player;

public class HealCommand implements Command {

    private Player jogador;

    public HealCommand(Player jogador) {
        this.jogador = jogador;
    }

    public void execute() {
        jogador.heal();
    }
}
