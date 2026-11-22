import greenfoot.*;

/** Inimigo 2: mesma direção, bem mais rápido e menor; 20% de chance de esquivar. */
public class InimigoRapido extends Inimigo {
    private final GreenfootImage[] frames = Sprites.pantera();

    public InimigoRapido() {
        super(20, 3.6, 8, 150, 0.2);
        setImage(frames[0]);
    }

    @Override
    public void executarAcao() {
        mover(-(getVelocidade() + getMundoJogo().getVelocidadeCenario()), 0);
        animar(frames, 6);
        atacarSeEncostar();
        removerSeSaiuDaTela();
    }

    @Override
    public void receberDano(double valor) {
        if (Greenfoot.getRandomNumber(100) < 20) return; // esquiva
        super.receberDano(valor);
    }
}
