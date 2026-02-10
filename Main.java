package torre;

import torre.combat.Combate;
import torre.core.Inimigo;
import torre.core.Player;
import torre.input.InputManager;
import torre.util.Utils;

public class Main {
    
    private static boolean enemy_encountered1 = false;
    private static boolean enemy_encountered2 = false;
    private static boolean enemy_encountered3 = false;
    private static boolean boss_encountered = false;
    
    private static Inimigo BOSS = new Inimigo("Cavaleiro Maldito", 200, 45);
    
    public static void main(String[] args) {
        InputManager.inicializarInputManager();
        
        while (!boss_encountered) {
            Utils.clearScreen();
            System.out.println("==============================");
            System.out.println("        A TORRE DE VALAC      ");
            System.out.println("==============================");
            System.out.println("        RPG - JAVA GAME       ");
            System.out.println("==============================\n");
            System.out.println("Bem-vindo, aventureiro!");
            System.out.println("Escolha uma opção para começar sua jornada:\n");
            System.out.println("1 - Iniciar Nova Jornada");
            System.out.println("2 - Sair da Torre");
            System.out.println("------------------------------");
            System.out.print("Opcao: ");
            
            int opcao = InputManager.aguardarEntradaCombate();
            
            if (opcao == 1) {
                Player jogador = Player.inicializarJogador();
                introducao(jogador);
            } else {
                System.out.println("Saindo do jogo...");
                break;
            }
        }
        
        InputManager.finalizarInputManager();
    }
    
    public static void introducao(Player jogador) {
        Utils.clearScreen();
        System.out.println("==============================");
        System.out.println("         A TORRE              ");
        System.out.println("==============================\n");
        System.out.println("# Introdução\n");
        System.out.println("\"Frio. Frio demais. Esses infinitos corredores que continuam a se alastrar nas profundezas estão começando a parecer repetitivos demais...\"\n");
        System.out.println("Ele estava lá há semanas, talvez meses, procurando algo, algo que começava a se esquecer...");
        System.out.println("As memórias começavam a se afogar nos contornos e entornos das escadas que levam cada vez mais fundo aos calabouços da torre.\n");
        System.out.println("A Torre de Valac surgiu no meio do reino de Gilmore, com a maldição de um cavaleiro executado por genocídio.");
        System.out.println("O rei então decidiu fazer uso dessa sina que manchou o reino, utilizando-a para a prisão de indivíduos considerados Cruéis para Além da Linha da Morte.");
        System.out.println("As maquinações que são utilizadas dentro da torre, e seus habitantes sobrenaturais, sempre serviram como punições viáveis para indivíduos malditos.");
        System.out.println("Mas não Elric. Elric veio em sã consciência, procurando o que lhe foi tomado, a herança de sua família, seu filho, arrastado para as profundezas da torre.\n");
        System.out.println("Ao menos é o que Elric pensa ser a verdade...\n");
        System.out.println("Pressione 1 para continuar...");
        InputManager.aguardarEntradaCombate();
        cena1(jogador);
    }
    
    public static void cena1(Player jogador) {
        Utils.clearScreen();
        System.out.println("#cena 1\n");
        System.out.println("\"Luz…\" - Você afirma - \"Estou vendo luz? Nessas profundezas?\"");
        System.out.println("A luz de uma pequena centelha de fogo é avistada um pouco abaixo de onde o aventureiro se localiza… Talvez um abrigo? Ou os restos de um outro prisioneiro? Você pode descer, ou voltar para a escuridão atrás de ti, arriscando mais um dia dentro desse labirinto.\n");
        
        System.out.println("1 - Descer para a luz");
        System.out.println("2 - Subir para as trevas e arriscar outro dia");
        System.out.print("Opcao: ");
        int op = InputManager.aguardarEntradaCombate();
        
        if (op == 1) {
            System.out.println("\nVocê desce mais as escadas, direcionando-se para a luz que avistou anteriormente.");
            System.out.println("Hesitante, cada passo em sua direção lhe faz temer pelo que está à frente.");
            System.out.println("Ao chegar no fundo, você olha ao redor, e não acredita no que está observando. Uma tocha, pregada numa parede, ilumina a sala conectada à outros 4 corredores. No meio, uma mesa com a nota \"Coma e beba.\" escrito com letras formais e bem caligrafadas. Não há dúvidas, alguém o esperava.\n");
            cena2(jogador);
        } else {
            System.out.println("\n\"Não vale a pena, há salteadores demais por essas bandas, estaria arriscando minha vida por uma falsa esperança\" - Pensa Elric, voltando atrás para o caminho de onde veio.");
            System.out.println("No fim, Elric fica perpetuamente preso, deixado na Torre que engoliu tantos outros em sua escuridão.");
            System.exit(0);
        }
    }
    
    public static void cena2(Player jogador) {
        Utils.clearScreen();
        System.out.println("#cena 2\n");
        System.out.println("Na mesa a sua frente, você avista uma garrafa do que parece ser vinho, um pão cortado, uma faca e queijo, este diferente do que tens, por não estar mofado. Copos e pratos bem postos decoram a mesa, como se esperassem por mais de uma pessoa, e como podes ver, o pão, o queijo e a bebida não estão inteiros, alguém já passou por lá. A sua barriga estremece.\n");
        
        System.out.println("1 - Comer do banquete");
        System.out.println("2 - Recusar a comida");
        System.out.print("Opcao: ");
        int op = InputManager.aguardarEntradaCombate();
        
        if (op == 1) {
            System.out.println("\nElric decide então provar da comida posta à sua frente, saciando sua fome e guardando parte do banquete como provisões para o resto da jornada.");
            System.out.println("Após se saciar, Elric sente suas forças retornarem, mas também um frio estranho subir-lhe pela espinha. \"Magia...\" — pensa Elric, cerrando os dentes. — \"Essa torre não brinca comigo sem motivo.\"\n");
        } else {
            System.out.println("\nVocê decide não se arriscar, recusando o banquete e aceitando a dor em sua barriga. Mas a escolha não vem sem consequências. A dor começa a ser muito forte, fazendo com que sofras (2) de dano.");
            jogador.hp -= 2;
        }
        
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        cena3(jogador);
    }
    
    public static void cena3(Player jogador) {
        Utils.clearScreen();
        System.out.println("#cena 3\n");
        System.out.println("Os quatro corredores diante de si parecem chamá-lo, cada um exalando um som diferente: o tilintar de metal, um choro baixo, uma gargalhada, silêncio absoluto e o eco distante de passos.\n");
        
        if (!enemy_encountered1) System.out.println("1 - Seguir o tilintar de metal");
        if (!enemy_encountered2) System.out.println("2 - Seguir o choro baixo");
        if (!enemy_encountered3) System.out.println("3 - Seguir a gargalhada");
        
        if (enemy_encountered1 && enemy_encountered2 && enemy_encountered3) {
            System.out.println("4 - Seguir o silêncio absoluto");
        } else {
            System.out.println("4 - Seguir o silêncio absoluto (caminho bloqueado)");
        }
        System.out.print("Opcao: ");
        int op = InputManager.aguardarEntradaCombate();
        
        switch (op) {
            case 1:
                Utils.clearScreen();
                if (!enemy_encountered1) {
                    System.out.println("\nElric segue o corredor, espada em punho. O tilintar se torna ensurdecedor até que ele encontra uma sala circular, onde um guerreiro espectral de armadura partida golpeia o ar, como se ainda lutasse contra inimigos invisíveis. Ao perceber Elric, o espectro berra:\n\"Olhe isso, um traidor vem me atormentar!\"\n");
                    
                    try {
                        Thread.sleep(10000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    
                    Combate.combate(jogador, Inimigo.generateEnemy("Guerreiro Espectral"));
                    
                    System.out.println("O espírito se desfaz em pó negro, mas não antes de murmurar: \"Você… foi o culpado… traidor…\"\n");
                    System.out.println("O espectro deixa para trás uma caixa com frascos de vidro contendo um liquido vermelho cheio de vida e parte de sua armadura cai ao chão.");
                    System.out.println("'isso pode me ajudar' - pensa Elric.");
                    
                    jogador.maxHp += 50;
                    jogador.hp += 50;
                    
                    System.out.println("\nPRESSIONE 1 PARA CONTINUAR");
                    InputManager.aguardarEntradaCombate();
                    
                    enemy_encountered1 = true;
                } else {
                    System.out.println("\nElric já enfrentou o Guerreiro Espectral antes. Ele decide seguir em frente, evitando a sala circular.");
                    System.out.println("\nPRESSIONE 1 PARA CONTINUAR");
                    InputManager.aguardarEntradaCombate();
                }
                break;
                
            case 2:
                Utils.clearScreen();
                if (!enemy_encountered2) {
                    System.out.println("\nSeguindo o lamento, Elric encontra uma cela aberta. Dentro dela, uma criança espectral chora abraçada a um cadáver acorrentado. Quando Elric se aproxima, a criança ergue a cabeça e mostra olhos vazios.\n\"Você… devolva meu pai…\"\n");
                    
                    try {
                        Thread.sleep(10000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    
                    Combate.combate(jogador, Inimigo.generateEnemy("Criança Espectral"));
                    
                    System.out.println("A criança desaparece em fumaça, gritando: \"Assassino!!!\"\n");
                    System.out.println("Ela deixou para trás uma lâmpada com luz azul cintilante, aparentemente afastando os espíritos desse lugar.");
                    
                    System.out.println("\nPRESSIONE 1 PARA CONTINUAR");
                    InputManager.aguardarEntradaCombate();
                    
                    enemy_encountered2 = true;
                } else {
                    System.out.println("\nElric já enfrentou a Criança Espectral antes. Ele decide seguir em frente, evitando a cela.");
                    System.out.println("\nPRESSIONE 1 PARA CONTINUAR");
                    InputManager.aguardarEntradaCombate();
                }
                break;
                
            case 3:
                Utils.clearScreen();
                if (!enemy_encountered3) {
                    System.out.println("\nO corredor o leva a uma grande sala onde esqueletos dançam em círculo, rindo e gargalhando de sua própria miséria. Assim que percebem Elric, todos sacam espadas enferrujadas, gritando profanidades e chacotas contra o cavaleiro.\n");
                    
                    try {
                        Thread.sleep(10000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    
                    Combate.combate(jogador, Inimigo.generateEnemy("Esqueletos Dançantes"));
                    
                    System.out.println("No chão, os esqueletos se reorganizam, formando uma palavra escrita em ossos: \"Genocida.\"\n");
                    System.out.println("A arma desses esqueletos cae ao chão, uma espada grande e poderosa.... Ela pode ser util");
                    
                    jogador.chanceOfHit += 15;
                    jogador.dano += 20;
                    
                    System.out.println("\nPRESSIONE 1 PARA CONTINUAR");
                    InputManager.aguardarEntradaCombate();
                    
                    enemy_encountered3 = true;
                } else {
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    
                    System.out.println("\nElric já enfrentou os Esqueletos Dançantes antes. Ele decide seguir em frente, evitando a sala.");
                    System.out.println("\nPRESSIONE 1 PARA CONTINUAR");
                    InputManager.aguardarEntradaCombate();
                }
                break;
                
            case 4:
                Utils.clearScreen();
                if (enemy_encountered1 && enemy_encountered2 && enemy_encountered3) {
                    if (!boss_encountered) {
                        System.out.println("\nNo caminho mais escuro, Elric sente o ar ficar pesado. Ao final do corredor, há um espelho negro. Quando ele olha para o reflexo, não vê a si mesmo, mas um cavaleiro em armadura negra, coberta de sangue. O reflexo ergue a espada e avança para fora do espelho.");
                        System.out.println("Ele vê O Cavaleiro Maldito, aquele a quem ele caçava, por ter levado seu filho perdido.\n");
                        
                        try {
                            Thread.sleep(10000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                        
                        Combate.combate(jogador, BOSS);
                        
                        System.out.println("\nAo vencê-lo, Elric recuou ofegante, o ódio pulsando enquanto encarava o Espelho Negro, cuja superfície não devolvia apenas seu rosto ferido, mas sombras em movimento, cidades em chamas e gritos que pareciam sair de sua própria memória.\nO reflexo então sorriu, cruel, vestindo a armadura esquecida, e a verdade o atravessou como uma lâmina, não havia outro monstro, não havia outro culpado, o genocida sempre fora ele, o Cavaleiro Maldito, e o espelho apenas lhe arrancara a última mentira.");
                        System.out.println("Fim da jornada.");
                        
                        boss_encountered = true;
                    }
                } else {
                    System.out.println("\nElric tenta avançar pelo corredor escuro, mas uma força invisível o bloqueia.");
                    System.out.println("\"Ainda não é sua hora...\" - uma voz ecoando pelas sombras.");
                    System.out.println("Você deve enfrentar os demais guardiões primeiro.\n");
                    System.out.println("PRESSIONE 1 PARA CONTINUAR");
                    InputManager.aguardarEntradaCombate();
                    cena3(jogador);
                    return;
                }
                break;
                
            default:
                System.out.println("Opcao invalida.");
                cena3(jogador);
        }
        
        if (!boss_encountered) {
            cena4(jogador);
        }
    }
    
    public static void cena4(Player jogador) {
        Utils.clearScreen();
        
        System.out.println("Ao fim do confronto, Elric se vê diante de seu reflexo no espelho negro. Não é por esse caminho ao qual ele deve seguir, então ele se afasta lentamente e retorna a sala anterior.");
        System.out.println("Ele percebe que a verdadeira batalha ainda está por vir.\n");
        System.out.println("Pressione 1 para continuar ....");
        
        InputManager.aguardarEntradaCombate();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        cena3(jogador);
    }
}