import greenfoot.*;

/** Inimigo 4: chefe. Entra na tela, patrulha, atira bolas de energia e enfurece com menos de 50% de vida. */
public class Boss extends Inimigo {
    private static final int X_ALVO = MundoJogo.LARGURA - 190;

    private final GreenfootImage[] frames = Sprites.bossAndando();
    private final GreenfootImage imagemTiro = Sprites.bossTiro();
    private int poseTiro;
    private boolean posicionado;
    private int sentido = 1;
    private int recargaTiro = 90;

    public Boss() {
        super(200, 1.2, 30, 2000, 0.0);
        setImage(frames[0]);
    }

    @Override
    public boolean isChefe() { return true; }

    @Override
    public void receberDano(double valor) {              // blindagem: 25% menos dano
        super.receberDano(valor * 0.75);
    }

    @Override
    public void executarAcao() {
        if (!posicionado) {
            mover(-2, 0);
            if (getX() <= X_ALVO) posicionado = true;
        } else {
            patrulhar();
        }
        atirar();
        atacarSeEncostar();
        if (poseTiro > 0) {
            poseTiro--;
            setImage(imagemTiro);
        } else {
            animar(frames, 15);
        }
    }

    private boolean enfurecido() { return getPercentualVida() < 0.5; }

    private void patrulhar() {
        double v = enfurecido() ? getVelocidade() * 1.8 : getVelocidade();
        if (getX() > X_ALVO + 60) sentido = -1;
        if (getX() < X_ALVO - 140) sentido = 1;
        mover(sentido * v, 0);
    }

    private void atirar() {
        if (--recargaTiro > 0) return;
        // bola sempre reta para a esquerda: dá para desviar pulando ou agachando
        getWorld().addObject(new BolaBoss(Math.PI, 15), getX() + Sprites.BOSS_CANO_X, getY() + Sprites.BOSS_CANO_Y);
        poseTiro = 15;
        getMundoJogo().getAudio().tocar(GerenciadorAudio.BOSS);
        recargaTiro = enfurecido() ? 55 : 100;
    }
}
