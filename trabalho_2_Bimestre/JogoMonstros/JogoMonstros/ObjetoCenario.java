import greenfoot.*;

/**
 * Pedaço (tile) do fundo, do tamanho da tela. Dois tiles lado a lado rolam para a esquerda
 * na velocidade do jogador e, ao sair da tela, voltam para a direita: o cenário nunca acaba.
 */
public class ObjetoCenario extends Actor {
    private double posX;
    private boolean iniciado;

    public ObjetoCenario(GreenfootImage imagem) {
        super();
        setImage(imagem);
    }

    public double getPosicao() { return iniciado ? posX : getX(); }

    public void definirPosicao(double x) {
        this.posX = x;
        this.iniciado = true;
    }

    public void setOpacidade(int valor) {
        getImage().setTransparency(Math.max(0, Math.min(255, valor)));
    }

    @Override
    public void act() {
        MundoJogo mundo = (MundoJogo) getWorld();
        if (mundo == null) return;
        if (!iniciado) { posX = getX(); iniciado = true; }
        posX -= mundo.getVelocidadeCenario();
        int largura = getImage().getWidth();
        if (posX + largura / 2 < 0) posX += 2 * largura;   // volta para a direita do outro tile
        setLocation((int) Math.round(posX), getY());
    }
}
