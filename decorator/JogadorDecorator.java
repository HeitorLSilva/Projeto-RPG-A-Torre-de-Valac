package torre.decorator;

public abstract class JogadorDecorator implements JogadorBase {
    protected JogadorBase jogador;

    public JogadorDecorator(JogadorBase jogador) {
        this.jogador = jogador;
    }

    @Override
    public int getDano() {
        return jogador.getDano();
    }

    @Override
    public int getChance() {
        return jogador.getChance();
    }
}
