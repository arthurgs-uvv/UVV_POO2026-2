import greenfoot.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Fábrica de sprites. Personagens vêm dos PNGs da pasta images/ (2 frames de caminhada cada,
 * mais uma pose de tiro para o jogador e para o boss). Projéteis, itens e cenário são desenhados por código.
 */
public final class Sprites {
    /** Posição da boca da arma, relativa ao centro da imagem. */
    public static final int JOGADOR_CANO_X = 38;
    public static final int JOGADOR_CANO_Y = -31;
    public static final int AGACHADO_CANO_X = 52;
    public static final int AGACHADO_CANO_Y = -16;
    public static final int BOSS_CANO_X = -80;
    public static final int BOSS_CANO_Y = -6;

    private static final Map<String, GreenfootImage> CACHE = new HashMap<>();

    private Sprites() { }

    private static GreenfootImage carregar(String arquivo) {
        GreenfootImage img = CACHE.get(arquivo);
        if (img == null) {
            img = new GreenfootImage(arquivo);
            CACHE.put(arquivo, img);
        }
        return img;
    }

    private static GreenfootImage[] par(String base) {
        return new GreenfootImage[] { carregar(base + "_a.png"), carregar(base + "_b.png") };
    }

    public static GreenfootImage[] jogadorAndando() { return par("jogador"); }
    public static GreenfootImage jogadorPulo() { return carregar("jogador_pulo.png"); }
    public static GreenfootImage jogadorAgachado() { return carregar("jogador_agachado.png"); }
    public static GreenfootImage jogadorTiro() { return carregar("jogador_tiro.png"); }
    public static GreenfootImage[] zumbiVinho() { return par("zumbi1"); }
    public static GreenfootImage[] zumbiPreto() { return par("zumbi2"); }
    public static GreenfootImage[] pantera() { return par("pantera"); }
    public static GreenfootImage[] corvo() { return par("corvo"); }
    public static GreenfootImage[] bossAndando() { return par("boss"); }
    public static GreenfootImage bossTiro() { return carregar("boss_tiro.png"); }

    public static GreenfootImage bala() {
        GreenfootImage img = new GreenfootImage(16, 6);
        img.setColor(new Color(255, 230, 80));
        img.fillOval(0, 0, 16, 6);
        return img;
    }

    public static GreenfootImage bolaBoss() {
        GreenfootImage img = new GreenfootImage(28, 28);
        img.setColor(new Color(200, 60, 220));
        img.fillOval(0, 0, 28, 28);
        img.setColor(new Color(255, 190, 255));
        img.fillOval(8, 8, 12, 12);
        return img;
    }

    public static GreenfootImage itemVida() {
        GreenfootImage img = new GreenfootImage(28, 28);
        img.setColor(Color.WHITE);
        img.fillOval(0, 0, 28, 28);
        img.setColor(new Color(220, 40, 40));
        img.fillRect(11, 5, 6, 18);
        img.fillRect(5, 11, 18, 6);
        return img;
    }

    public static GreenfootImage itemMunicao() {
        GreenfootImage img = new GreenfootImage(28, 28);
        img.setColor(new Color(50, 80, 50));
        img.fillRect(0, 4, 28, 22);
        img.setColor(new Color(240, 200, 60));
        img.fillRect(5, 8, 4, 14);
        img.fillRect(12, 8, 4, 14);
        img.fillRect(19, 8, 4, 14);
        return img;
    }
}
