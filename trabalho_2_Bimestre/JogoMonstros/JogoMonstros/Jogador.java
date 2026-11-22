import greenfoot.*;

/**
 * Jogador: anda SEMPRE para a direita (o cenário rola). Direita/D = avança mais rápido e vai
 * para frente na tela; Esquerda/A = anda devagar e recua na tela, mas nunca para.
 * W/↑: pular | S/↓: agachar | ESPAÇO: atirar (sempre em linha reta).
 */
public class Jogador extends EntidadeMovel {
    private static final int LIMITE_ESQ = 90;
    private static final int LIMITE_DIR = 420;
    private static final double GRAVIDADE = 0.75;
    private static final double FORCA_PULO = 14.5;

    private int municao;
    private int municaoMaxima;
    private double velocidadeCaminhada;
    private double danoTiro;
    private int recargaTiro;
    private int invulneravel;
    private int contadorAnim;
    private int poseTiro;
    private double velocidadeY;
    private boolean noChao = true;
    private boolean agachado;
    private final GreenfootImage[] frames = Sprites.jogadorAndando();
    private final GreenfootImage imagemTiro = Sprites.jogadorTiro();
    private final GreenfootImage imagemPulo = Sprites.jogadorPulo();
    private final GreenfootImage imagemAgachado = Sprites.jogadorAgachado();

    public Jogador() {
        super(100, 1.8);                 // [POO: Herança] super() repassa vida e velocidade
        this.municaoMaxima = 50;
        setMunicao(30);
        this.velocidadeCaminhada = 2.0;
        this.danoTiro = 12;
        setImage(frames[0]);
    }

    // ---- encapsulamento com validação ----
    public int getMunicao() { return municao; }
    public void setMunicao(int municao) { this.municao = Math.max(0, Math.min(municao, municaoMaxima)); }
    public int getMunicaoMaxima() { return municaoMaxima; }
    public double getVelocidadeCaminhada() { return velocidadeCaminhada; }
    public void setVelocidadeCaminhada(double v) { this.velocidadeCaminhada = Math.max(1.0, Math.min(v, 4.0)); } // nunca zero
    public double getDanoTiro() { return danoTiro; }
    public boolean isAgachado() { return agachado; }

    @Override
    public void executarAcao() {
        agachado = noChao && (Greenfoot.isKeyDown("down") || Greenfoot.isKeyDown("s"));
        tratarMovimento();
        animar();            // escolhe a imagem (a altura dela define onde ficam os pés)
        tratarPulo();
        tratarTiro();
        if (recargaTiro > 0) recargaTiro--;
        if (invulneravel > 0) invulneravel--;
        if (poseTiro > 0) poseTiro--;
        if (contadorAnim % 30 == 0) setMunicao(municao + 1);   // munição regenera devagar
    }

    private void tratarMovimento() {
        double alvo = 2.0;
        double avancoTela = 0;
        if (Greenfoot.isKeyDown("right") || Greenfoot.isKeyDown("d")) {
            alvo = 3.5;
            avancoTela = getVelocidade();
        } else if (Greenfoot.isKeyDown("left") || Greenfoot.isKeyDown("a")) {
            alvo = 1.0;
            avancoTela = -getVelocidade();
        }
        setVelocidadeCaminhada(alvo);
        int futuro = (int) Math.round(getX() + avancoTela);
        if (futuro >= LIMITE_ESQ && futuro <= LIMITE_DIR) mover(avancoTela, 0);
    }

    /** W ou seta para cima: pula. No chão, mantém os pés alinhados ao solo (mesmo agachado). */
    private void tratarPulo() {
        int chaoY = MundoJogo.CHAO - getImage().getHeight() / 2;
        if (noChao) {
            if (agachado || !(Greenfoot.isKeyDown("up") || Greenfoot.isKeyDown("w"))) {
                mover(0, chaoY - getY());
                return;
            }
            velocidadeY = -FORCA_PULO;
            noChao = false;
            getMundoJogo().getAudio().tocar(GerenciadorAudio.PULO);
        }
        velocidadeY += GRAVIDADE;
        if (getY() + velocidadeY >= chaoY) {
            mover(0, chaoY - getY());
            velocidadeY = 0;
            noChao = true;
        } else {
            mover(0, velocidadeY);
        }
    }

    private void tratarTiro() {
        if (Greenfoot.isKeyDown("space")) atirar();
    }

    /** O tiro sai sempre na horizontal, da boca da arma (que muda de altura ao agachar). */
    private void atirar() {
        if (recargaTiro > 0) return;
        MundoJogo mundo = getMundoJogo();
        if (municao <= 0) {
            recargaTiro = 15;
            mundo.getAudio().tocar(GerenciadorAudio.VAZIO);
            return;
        }
        int origemX = getX() + (agachado ? Sprites.AGACHADO_CANO_X : Sprites.JOGADOR_CANO_X);
        int origemY = getY() + (agachado ? Sprites.AGACHADO_CANO_Y : Sprites.JOGADOR_CANO_Y);
        mundo.addObject(new BalaJogador(danoTiro), origemX, origemY);
        setMunicao(municao - 1);
        recargaTiro = 12;
        poseTiro = 10;
        mundo.getAudio().tocar(GerenciadorAudio.TIRO);
    }

    private void animar() {
        contadorAnim++;
        int idx = (int) (contadorAnim / (12 - velocidadeCaminhada * 2)) % 2; // anima mais rápido ao correr
        GreenfootImage img;
        if (!noChao) img = imagemPulo;
        else if (agachado) img = imagemAgachado;
        else if (poseTiro > 0) img = imagemTiro;
        else img = frames[idx];
        img.setTransparency(invulneravel > 0 && (invulneravel / 4) % 2 == 0 ? 110 : 255);
        setImage(img);
    }

    @Override
    public void receberDano(double valor) {          // [POO: Polimorfismo] @Override
        if (invulneravel > 0) return;
        super.receberDano(valor);
        if (estaVivo()) {
            invulneravel = 45;
            getMundoJogo().getAudio().tocar(GerenciadorAudio.DANO);
        }
    }

    @Override
    protected void morrer() {
        getMundoJogo().terminarJogo(false);
    }
}
