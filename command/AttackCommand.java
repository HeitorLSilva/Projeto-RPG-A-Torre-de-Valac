package torre.command;

import torre.core.Player;
import torre.core.Inimigo;

public class AttackCommand implements Command {

    private Player jogador;
    private Inimigo inimigo;

    public AttackCommand(Player jogador, Inimigo inimigo) {
        this.jogador = jogador;
        this.inimigo = inimigo;
    }

    public void execute() {
        jogador.attack(inimigo);
    }
}
