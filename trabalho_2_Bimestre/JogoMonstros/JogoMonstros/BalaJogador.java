import greenfoot.*;

/** Tiro do jogador: sempre reto para a direita; acerta qualquer Inimigo (tipo abstrato). */
public class BalaJogador extends Projetil {
    public BalaJogador(double dano) {
        super(0, 14, dano, Sprites.bala());
    }

    @Override
    protected boolean tentarAcertar() {
        Inimigo alvo = (Inimigo) getOneIntersectingObject(Inimigo.class);
        if (alvo == null) return false;
        alvo.receberDano(getDano());                     // polimorfismo: cada inimigo reage de um jeito
        ((MundoJogo) getWorld()).getAudio().tocar(GerenciadorAudio.ACERTO);
        return true;
    }
}
