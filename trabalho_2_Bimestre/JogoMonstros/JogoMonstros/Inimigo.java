import greenfoot.*;

/** Subfamília abstrata de inimigos. Cada tipo concreto define sua própria IA em executarAcao(). */
public abstract class Inimigo extends EntidadeMovel {
    private double danoBase;
    private int pontos;
    private double chanceDrop;
    private int recargaContato;
    private int contadorFrames;

    public Inimigo(double vida, double velocidade, double danoBase, int pontos, double chanceDrop) {
        super(vida, velocidade);                      // [POO: Herança] super()
        setDanoBase(danoBase);
        setPontos(pontos);
        setChanceDrop(chanceDrop);
    }

    public double getDanoBase() { return danoBase; }
    public void setDanoBase(double danoBase) { this.danoBase = Math.max(0, danoBase); }
    public int getPontos() { return pontos; }
    public void setPontos(int pontos) { this.pontos = Math.max(0, pontos); }
    public double getChanceDrop() { return chanceDrop; }
    public void setChanceDrop(double c) { this.chanceDrop = Math.max(0, Math.min(1, c)); }

    /** Polimorfismo: o Boss sobrescreve para indicar que é o chefe. */
    public boolean isChefe() { return false; }

    /** Polimorfismo: o voador sobrescreve para nascer no alto da tela. */
    public int getYInicial() { return MundoJogo.CHAO - getImage().getHeight() / 2; }

    @Override
    protected void morrer() {
        MundoJogo mundo = getMundoJogo();
        mundo.getPlacar().registrarAbate(this);       // delegação: cálculo de pontos
        mundo.getAudio().tocar(GerenciadorAudio.MORTE); // delegação: som
        dropar(mundo);
        mundo.removeObject(this);
        mundo.getFases().registrarAbate(this);        // delegação: progressão de fases
    }

    private void dropar(MundoJogo mundo) {
        if (Greenfoot.getRandomNumber(100) < chanceDrop * 100) {
            ItemColetavel item = Greenfoot.getRandomNumber(2) == 0 ? new ItemVida() : new ItemMunicao();
            mundo.addObject(item, getX(), MundoJogo.CHAO - 16);
        }
    }

    protected void atacarSeEncostar() {
        if (recargaContato > 0) { recargaContato--; return; }
        Jogador alvo = (Jogador) getOneIntersectingObject(Jogador.class);
        if (alvo != null) {
            alvo.receberDano(danoBase);
            recargaContato = 40;
        }
    }

    protected void removerSeSaiuDaTela() {
        if (getX() < -150) getWorld().removeObject(this);
    }

    protected void animar(GreenfootImage[] frames, int intervalo) {
        contadorFrames++;
        setImage(frames[(contadorFrames / intervalo) % frames.length]);
    }
}
