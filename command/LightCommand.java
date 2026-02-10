package torre.command;

import torre.core.Player;
import torre.core.Inimigo;

public class LightCommand implements Command {

    private Player jogador;
    private Inimigo inimigo;

    public LightCommand(Player jogador, Inimigo inimigo) {
        this.jogador = jogador;
        this.inimigo = inimigo;
    }

    public void execute() {
        jogador.useLight(inimigo);
    }
}