package torre.core;

import java.util.Random;

public class Inimigo {

    public String nome;
    public int hp = 100;
    public int dano;
    public boolean stuned;
    public int cooldownStun;

    private static final Random rand = new Random();

    public Inimigo(String nome) {
        this.nome = nome;
        this.dano = rand.nextInt(15) + 5;
    }

    public Inimigo(String nome, int hp, int dano) {
        this.nome = nome;
        this.hp = hp;
        this.dano = dano;
    }

    public static Inimigo generateEnemy(String nome) {
        return new Inimigo(nome);
    }

    public void sortEnemyAction(Player jogador) {
        if (rand.nextBoolean()) {
            jogador.hp -= dano;
            System.out.println(nome + " atacou!");
        } else {
            System.out.println(nome + " hesitou...");
        }
    }

    public void enemyStunnedCont() {
        cooldownStun--;
        if (cooldownStun <= 0) {
            stuned = false;
            System.out.println(nome + " recuperou-se do stun!");
        }
    }
}