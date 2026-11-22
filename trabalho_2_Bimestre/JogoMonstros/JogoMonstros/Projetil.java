import greenfoot.*;

/**
 * FAMÍLIA 2 (abstrata): projéteis.
 * Projetil -> BalaJogador | BolaBoss
 */
public abstract class Projetil extends Actor {
    private double dano;
    private double velocidade;
    private final double dirX;
    private final double dirY;
    private double posX;
    private double posY;
    private boolean iniciado;

    public Projetil(double angulo, double velocidade, double dano, GreenfootImage imagem) {
        super();
        setDano(dano);
        setVelocidade(velocidade);
        this.dirX = Math.cos(angulo);
        this.dirY = Math.sin(angulo);
        setImage(imagem);
        setRotation((int) Math.toDegrees(angulo));
    }

    public double getDano() { return dano; }
    public void setDano(double dano) { this.dano = Math.max(0, dano); }
    public double getVelocidade() { return velocidade; }
    public void setVelocidade(double v) { this.velocidade = Math.max(0, v); }

    /** Cada projétil define quem ele acerta e como (polimorfismo). Retorna true se acertou. */
    protected abstract boolean tentarAcertar();

    @Override
    public final void act() {
        MundoJogo mundo = (MundoJogo) getWorld();
        if (mundo == null || mundo.getEstado() != EstadoJogo.JOGANDO) return;
        if (!iniciado) { posX = getX(); posY = getY(); iniciado = true; }
        posX += dirX * velocidade;
        posY += dirY * velocidade;
        setLocation((int) Math.round(posX), (int) Math.round(posY));
        if (tentarAcertar()) { mundo.removeObject(this); return; }
        if (getX() < -60 || getX() > MundoJogo.LARGURA + 60 || getY() < -60 || getY() > MundoJogo.ALTURA + 60) {
            mundo.removeObject(this);
        }
    }
}
