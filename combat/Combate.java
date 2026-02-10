package torre.combat;

import torre.command.*;
import torre.core.*;
import torre.input.InputManager;
import torre.util.Utils;

import java.util.HashMap;
import java.util.Map;

public class Combate {

    public static void combate(Player jogador, Inimigo inimigo) {

        InputManager.inicializarInputManager();
        Map<Integer, Command> comandos = new HashMap<>();

        while (jogador.isAlive() && inimigo.hp > 0) {

            Utils.clearScreen();
            System.out.println("HP Jogador: " + jogador.hp);
            System.out.println("HP " + inimigo.nome + ": " + inimigo.hp);

            comandos.clear();
            comandos.put(1, new AttackCommand(jogador, inimigo));
            comandos.put(2, new DefenseCommand(jogador));
            comandos.put(3, new HealCommand(jogador));
            comandos.put(4, new LightCommand(jogador, inimigo));

            System.out.println("[1] Atacar [2] Defender [3] Curar [4] Luz");

            Command cmd = comandos.get(InputManager.aguardarEntradaCombate());
            if (cmd != null) cmd.execute();

            if (inimigo.stuned) inimigo.enemyStunnedCont();
            else inimigo.sortEnemyAction(jogador);

            jogador.cooldownLight();
            
            try {
                Thread.sleep(2000); // Aguarda 2 segundos para ler as descrições
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        InputManager.finalizarInputManager();
    }
}