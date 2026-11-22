import greenfoot.*;

/**
 * FAMÍLIA 1 (abstrata): toda entidade viva do jogo.
 * EntidadeMovel -> Jogador
 * EntidadeMovel -> Inimigo (abstrata) -> InimigoNormal | InimigoRapido | InimigoVoador | Boss
 */
public abstract class EntidadeMovel extends Actor {
    // [POO: Encapsulamento] atributos de estado sempre private
    private double vida;
    private double vidaMaxima;
    private double velocidade;
    private double posX;
    private double posY;
    private boolean posicaoIniciada;

    public EntidadeMovel(double vidaMaxima, double velocidade) {
        super();
        this.vidaMaxima = Math.max(1, vidaMaxima);
        this.vida = this.vidaMaxima;
        setVelocidade(velocidade);
    }

    // ---- acessores e modificadores com validação de regra de negócio ----
    public double getVida() { return vida; }

    public void setVida(double vida) {
        this.vida = Math.max(0, Math.min(vida, vidaMaxima)); // nunca negativa, nunca acima do máximo
    }

    public double getVidaMaxima() { return vidaMaxima; }

    public void setVidaMaxima(double vidaMaxima) {
        if (vidaMaxima <= 0) return;                         // regra: máximo deve ser positivo
        this.vidaMaxima = vidaMaxima;
        if (vida > vidaMaxima) vida = vidaMaxima;
    }

    public double getVelocidade() { return velocidade; }

    public void setVelocidade(double velocidade) {
        this.velocidade = Math.max(0, velocidade);           // regra: sem velocidade negativa
    }

    public double getPercentualVida() { return vida / vidaMaxima; }

    public boolean estaVivo() { return vida > 0; }

    /** Método base; subclasses sobrescrevem (@Override) para comportamentos próprios. */
    public void receberDano(double valor) {
        if (valor <= 0 || getWorld() == null) return;
        setVida(vida - valor);
        if (!estaVivo()) morrer();
    }

    // [POO: Abstração] contratos que cada subclasse concreta deve cumprir
    public abstract void executarAcao();

    protected abstract void morrer();

    @Override
    public final void act() {
        if (getWorld() == null || !jogoEmAndamento()) return;
        executarAcao();
    }

    protected MundoJogo getMundoJogo() { return (MundoJogo) getWorld(); }

    protected boolean jogoEmAndamento() {
        return getMundoJogo().getEstado() == EstadoJogo.JOGANDO;
    }

    /** Movimento com precisão fracionária (o Greenfoot só aceita posições inteiras). */
    protected void mover(double dx, double dy) {
        if (!posicaoIniciada) {
            posX = getX();
            posY = getY();
            posicaoIniciada = true;
        }
        posX += dx;
        posY += dy;
        setLocation((int) Math.round(posX), (int) Math.round(posY));
    }
}
