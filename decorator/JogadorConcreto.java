package torre.decorator;

import torre.core.Player;

public class JogadorConcreto implements JogadorBase {

    private Player jogador;

    public JogadorConcreto(Player jogador) {
        this.jogador = jogador;
    }

    public int getDano() {
        return jogador.dano;
    }

    public int getChance() {
        return jogador.chanceOfHit;
    }
}
