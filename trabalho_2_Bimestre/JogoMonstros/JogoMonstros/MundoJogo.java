import greenfoot.*;

/**
 * Mundo principal. [POO: Composição] possui, durante toda a sua vida:
 * Jogador, Cenario (lista de decorativos), PainelHUD, GerenciadorFases, GerenciadorAudio e Placar.
 * O mundo só coordena o estado da partida; o resto é delegado.
 */
public class MundoJogo extends World {
    public static final int LARGURA = 900;
    public static final int ALTURA = 500;
    public static final int CHAO = 430;

    private EstadoJogo estado = EstadoJogo.INICIO;
    private final Jogador jogador;
    private final Cenario cenario;
    private final PainelHUD hud;
    private final GerenciadorFases fases;
    private final GerenciadorAudio audio;
    private final Placar placar;
    private TelaMensagem telaAtual;
    private int espera = 30;

    public MundoJogo() {
        super(LARGURA, ALTURA, 1, false);
        setPaintOrder(TelaMensagem.class, PainelHUD.class, Projetil.class,
                      Boss.class, Inimigo.class, Jogador.class, ItemColetavel.class, ObjetoCenario.class);
        audio = new GerenciadorAudio();
        placar = new Placar();
        cenario = new Cenario(this, Ambiente.CIDADE);
        jogador = new Jogador();
        addObject(jogador, 150, CHAO - jogador.getImage().getHeight() / 2);
        fases = new GerenciadorFases(this);
        hud = new PainelHUD(this);
        addObject(hud, LARGURA / 2, 70);

        String[] linhas = {
            "Você anda sempre para a direita. Não pare!",
            "→ / D: avançar     ← / A: recuar (mas nunca parar)",
            "W / ↑: pular     S / ↓: agachar",
            "ESPAÇO: atirar (sempre em linha reta)",
            "",
            "Pressione ENTER para começar"
        };
        telaAtual = new TelaMensagem("MONSTROS DA ESTRADA", linhas, new Color(255, 200, 60));
        addObject(telaAtual, LARGURA / 2, ALTURA / 2);
    }


    @Override
    public void act() {
        if (espera > 0) espera--;
        cenario.atualizar();
        switch (estado) {
            case INICIO:
                if (espera == 0 && Greenfoot.isKeyDown("enter")) iniciar();
                break;
            case JOGANDO:
                fases.atualizar();
                placar.atualizar();
                break;
            default: // VITORIA ou DERROTA
                if (espera == 0 && Greenfoot.isKeyDown("enter")) Greenfoot.setWorld(new MundoJogo());
                break;
        }
    }

    private void iniciar() {
        estado = EstadoJogo.JOGANDO;
        removeObject(telaAtual);
        telaAtual = null;
        hud.mostrarAviso("FASE 1");
    }

    public void terminarJogo(boolean venceu) {
        if (estado != EstadoJogo.JOGANDO) return;
        estado = venceu ? EstadoJogo.VITORIA : EstadoJogo.DERROTA;
        String[] linhas = { "Pontuação final: " + placar.getPontos(), "", "Pressione ENTER para jogar novamente" };
        telaAtual = new TelaMensagem(venceu ? "VOCÊ VENCEU!" : "GAME OVER", linhas,
                                     venceu ? new Color(90, 220, 120) : new Color(230, 60, 60));
        addObject(telaAtual, LARGURA / 2, ALTURA / 2);
        audio.tocar(venceu ? GerenciadorAudio.VITORIA : GerenciadorAudio.DERROTA);
        espera = 60;
    }

    /** Velocidade com que o cenário rola para a esquerda (= velocidade com que o jogador "anda"). */
    public double getVelocidadeCenario() {
        switch (estado) {
            case JOGANDO: return jogador.getVelocidadeCaminhada();
            case INICIO:  return 0.6;
            default:      return 0;
        }
    }

    public EstadoJogo getEstado() { return estado; }
    public Jogador getJogador() { return jogador; }
    public Cenario getCenario() { return cenario; }
    public PainelHUD getHud() { return hud; }
    public GerenciadorFases getFases() { return fases; }
    public GerenciadorAudio getAudio() { return audio; }
    public Placar getPlacar() { return placar; }
}
