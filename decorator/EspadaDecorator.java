package torre.decorator;

public class EspadaDecorator extends JogadorDecorator {

    public EspadaDecorator(JogadorBase jogador) {
        super(jogador);
    }

    public int getDano() {
        return super.getDano() + 20;
    }
}

