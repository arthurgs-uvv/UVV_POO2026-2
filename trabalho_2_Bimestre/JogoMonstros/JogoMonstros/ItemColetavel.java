import greenfoot.*;

/**
 * FAMÍLIA 3 (abstrata): itens coletáveis.
 * ItemColetavel -> ItemVida | ItemMunicao
 */
public abstract class ItemColetavel extends Actor {
    private double posX;
    private boolean iniciado;
    private int tempoDeVida = 600;

    public ItemColetavel(GreenfootImage imagem) {
        super();
        setImage(imagem);
    }

    /** Efeito específico de cada item (polimorfismo). */
    public abstract void aplicarEfeito(Jogador jogador);

    @Override
    public void act() {
        MundoJogo mundo = (MundoJogo) getWorld();
        if (mundo == null || mundo.getEstado() != EstadoJogo.JOGANDO) return;
        if (!iniciado) { posX = getX(); iniciado = true; }
        posX -= mundo.getVelocidadeCenario();              // o item fica "no chão", rolando com o cenário
        setLocation((int) Math.round(posX), getY());
        Jogador jogador = (Jogador) getOneIntersectingObject(Jogador.class);
        if (jogador != null) {
            aplicarEfeito(jogador);
            mundo.getAudio().tocar(GerenciadorAudio.ITEM);
            mundo.removeObject(this);
        } else if (--tempoDeVida <= 0 || getX() < -40) {
            mundo.removeObject(this);
        }
    }
}
