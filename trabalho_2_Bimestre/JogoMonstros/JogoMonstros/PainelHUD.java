import greenfoot.*;
import java.util.List;

/** HUD: vida, munição, pontuação/combo, fase, barra do boss e avisos. */
public class PainelHUD extends Actor {
    private static final int ALTURA_IMAGEM = 140;

    private final MundoJogo mundo;
    private final Font fonte = new Font("Arial", true, false, 16);
    private String aviso = "";
    private int tempoAviso;

    public PainelHUD(MundoJogo mundo) {
        super();
        this.mundo = mundo;
        setImage(new GreenfootImage(MundoJogo.LARGURA, ALTURA_IMAGEM));
    }

    public void mostrarAviso(String texto) {
        this.aviso = texto;
        this.tempoAviso = 120;
    }

    @Override
    public void act() {
        if (getWorld() == null) return;
        GreenfootImage img = getImage();
        img.clear();
        Jogador j = mundo.getJogador();

        img.setColor(new Color(0, 0, 0, 150));
        img.fillRect(0, 0, MundoJogo.LARGURA, 64);
        img.setFont(fonte);
        img.setColor(Color.WHITE);
        img.drawString("VIDA " + (int) j.getVida() + "/" + (int) j.getVidaMaxima(), 15, 24);
        img.drawString("MUNIÇÃO " + j.getMunicao() + "/" + j.getMunicaoMaxima(), 260, 24);
        Placar placar = mundo.getPlacar();
        String combo = placar.getCombo() > 1 ? "  x" + placar.getCombo() : "";
        img.drawString("PONTOS " + placar.getPontos() + combo, 540, 24);
        img.drawString("FASE " + mundo.getFases().getFaseAtual() + "/" + GerenciadorFases.TOTAL_FASES, 780, 24);

        barra(img, 15, 32, 200, 14, j.getVida() / j.getVidaMaxima(), new Color(220, 60, 60));
        barra(img, 260, 32, 200, 14, j.getMunicao() / (double) j.getMunicaoMaxima(), new Color(240, 200, 60));

        List<Boss> chefes = mundo.getObjects(Boss.class);
        if (!chefes.isEmpty()) {
            img.setColor(Color.WHITE);
            img.drawString("BOSS", 215, 86);
            barra(img, 270, 72, 400, 16, chefes.get(0).getPercentualVida(), new Color(170, 60, 200));
        }

        if (tempoAviso > 0) {
            tempoAviso--;
            GreenfootImage t = new GreenfootImage(aviso, 44, Color.WHITE, new Color(0, 0, 0, 0));
            img.drawImage(t, (MundoJogo.LARGURA - t.getWidth()) / 2, 100);
        }
    }

    private void barra(GreenfootImage img, int x, int y, int w, int h, double pct, Color cor) {
        pct = Math.max(0, Math.min(1, pct));
        img.setColor(new Color(40, 40, 40));
        img.fillRect(x, y, w, h);
        img.setColor(cor);
        img.fillRect(x, y, (int) (w * pct), h);
        img.setColor(Color.WHITE);
        img.drawRect(x, y, w, h);
    }
}
