package torre.decorator;

public class PrecisaoDecorator extends JogadorDecorator {

    public PrecisaoDecorator(JogadorBase jogador) {
        super(jogador);
    }

    public int getChance() {
        return super.getChance() + 15;
    }
}
