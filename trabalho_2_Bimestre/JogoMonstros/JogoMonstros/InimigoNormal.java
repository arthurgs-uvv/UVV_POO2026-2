import greenfoot.*;

/** Inimigo 1: direita -> esquerda em velocidade normal, com leve armadura. */
public class InimigoNormal extends Inimigo {
    private final GreenfootImage[] frames;

    public InimigoNormal() {
        super(40, 1.6, 10, 100, 0.25);
        // dois visuais (zumbi de terno vinho ou preto); o comportamento é o mesmo
        frames = Greenfoot.getRandomNumber(2) == 0 ? Sprites.zumbiVinho() : Sprites.zumbiPreto();
        setImage(frames[0]);
    }

    @Override
    public void executarAcao() {
        mover(-(getVelocidade() + getMundoJogo().getVelocidadeCenario()), 0);
        animar(frames, 14);
        atacarSeEncostar();
        removerSeSaiuDaTela();
    }

    @Override
    public void receberDano(double valor) {          // armadura: reduz 10% do dano
        super.receberDano(valor * 0.9);
    }
}
