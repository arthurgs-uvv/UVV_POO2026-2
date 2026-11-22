import greenfoot.*;

/** Inimigo 3: nasce no alto à direita e mergulha em direção ao jogador (kamikaze). */
public class InimigoVoador extends Inimigo {
    private final GreenfootImage[] frames = Sprites.corvo();

    public InimigoVoador() {
        super(25, 2.6, 15, 200, 0.3);
        setImage(frames[0]);
    }

    @Override
    public int getYInicial() { return 60; }

    @Override
    public void executarAcao() {
        Jogador alvo = getMundoJogo().getJogador();
        double dx = alvo.getX() - getX();
        double dy = alvo.getY() - getY();
        double dist = Math.hypot(dx, dy);
        if (dist > 0) mover(dx / dist * getVelocidade(), dy / dist * getVelocidade());
        animar(frames, 6);
        if (intersects(alvo)) {
            alvo.receberDano(getDanoBase());
            getWorld().removeObject(this);               // explode ao atingir
        }
    }
}
