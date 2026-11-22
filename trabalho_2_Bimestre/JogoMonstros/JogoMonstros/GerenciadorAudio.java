import greenfoot.*;

/** Delegação: toda a lógica de som fica aqui. Falta de arquivo nunca derruba o jogo. */
public class GerenciadorAudio {
    public static final String TIRO = "tiro.wav";
    public static final String ACERTO = "acerto.wav";
    public static final String DANO = "dano.wav";
    public static final String MORTE = "morte.wav";
    public static final String ITEM = "item.wav";
    public static final String PULO = "pulo.wav";
    public static final String BOSS = "boss.wav";
    public static final String VAZIO = "vazio.wav";
    public static final String VITORIA = "vitoria.wav";
    public static final String DERROTA = "derrota.wav";

    private boolean ativo = true;

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    public void tocar(String arquivo) {
        if (!ativo) return;
        try {
            Greenfoot.playSound(arquivo);
        } catch (IllegalArgumentException e) {
            // arquivo ausente: ignora
        }
    }
}
