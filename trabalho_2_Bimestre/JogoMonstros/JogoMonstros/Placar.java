/** Delegação: cálculo de pontuação e combo. */
public class Placar {
    private int pontos;
    private int combo;
    private int tempoCombo;

    public int getPontos() { return pontos; }
    public int getCombo() { return combo; }

    public void registrarAbate(Inimigo inimigo) {
        combo = Math.min(combo + 1, 5);
        tempoCombo = 180;
        pontos += inimigo.getPontos() * combo;
    }

    public void atualizar() {
        if (combo > 0 && --tempoCombo <= 0) combo = 0;
    }
}
