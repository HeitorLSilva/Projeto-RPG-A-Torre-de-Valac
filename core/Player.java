package torre.core;

import java.util.Random;

public class Player {

    public int hp = 100;
    public int maxHp = 100;
    public int dano = 20;
    public int chanceOfHit = 60;

    public boolean inDefence1;
    public boolean inDefence2;

    public boolean potionReleased = true;
    public int potionQuantity = 3;

    public boolean lightReleased = true;
    public int lightCooldown = 0;

    private static final Random rand = new Random();

    public static Player inicializarJogador() {
        return new Player();
    }

    public void attack(Inimigo inimigo) {
        if (rand.nextInt(100) < chanceOfHit) {
            inimigo.hp -= dano;
            System.out.println("Você causou " + dano + " de dano!");
        } else {
            System.out.println("Ataque falhou!");
        }
    }

    public void defense() {
        inDefence1 = true;
        inDefence2 = true;
        System.out.println("Defesa ativada!");
    }

    public void heal() {
        if (potionQuantity > 0) {
            hp = Math.min(maxHp, hp + 10);
            potionQuantity--;
            System.out.println("Curou 10 HP!");
        }
    }

    public void useLight(Inimigo inimigo) {
        inimigo.stuned = true;
        inimigo.cooldownStun = 3;
        lightCooldown = 3;
        System.out.println("Inimigo atordoado!");
    }

    public void cooldownLight() {
        if (lightCooldown > 0) lightCooldown--;
    }

    public boolean isAlive() {
        return hp > 0;
    }
}