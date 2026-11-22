import greenfoot.*;

/** Tela cheia translúcida usada no início, na vitória e na derrota. */
public class TelaMensagem extends Actor {
    public TelaMensagem(String titulo, String[] linhas, Color cor) {
        super();
        GreenfootImage img = new GreenfootImage(MundoJogo.LARGURA, MundoJogo.ALTURA);
        img.setColor(new Color(0, 0, 0, 175));
        img.fillRect(0, 0, MundoJogo.LARGURA, MundoJogo.ALTURA);
        Color vazio = new Color(0, 0, 0, 0);
        GreenfootImage t = new GreenfootImage(titulo, 56, cor, vazio);
        img.drawImage(t, (MundoJogo.LARGURA - t.getWidth()) / 2, 120);
        int y = 220;
        for (String linha : linhas) {
            GreenfootImage l = new GreenfootImage(linha, 22, Color.WHITE, vazio);
            img.drawImage(l, (MundoJogo.LARGURA - l.getWidth()) / 2, y);
            y += 36;
        }
        setImage(img);
    }
}
