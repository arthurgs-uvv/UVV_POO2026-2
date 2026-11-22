import greenfoot.*;

/** Projétil do Boss: acerta o Jogador. */
public class BolaBoss extends Projetil {
    public BolaBoss(double angulo, double dano) {
        super(angulo, 6, dano, Sprites.bolaBoss());
    }

    @Override
    protected boolean tentarAcertar() {
        Jogador alvo = (Jogador) getOneIntersectingObject(Jogador.class);
        if (alvo == null) return false;
        alvo.receberDano(getDano());
        return true;
    }
}
