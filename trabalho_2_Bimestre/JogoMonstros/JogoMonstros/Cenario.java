import greenfoot.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Composição: o mundo possui um Cenario, que possui a lista de tiles (ObjetoCenario) do fundo.
 * Cada tile é a imagem do ambiente; o segundo é a mesma imagem espelhada, o que garante emenda perfeita.
 * Ao mudar de fase o fundo escurece, troca de ambiente e volta a clarear.
 */
public class Cenario {
    private static final int METADE_TRANSICAO = 30;

    private final MundoJogo mundo;
    private final List<ObjetoCenario> objetos = new ArrayList<>();
    private Ambiente ambiente;
    private Ambiente proximo;
    private int tempoTransicao;

    public Cenario(MundoJogo mundo, Ambiente inicial) {
        this.mundo = mundo;
        this.ambiente = inicial;
        int largura = MundoJogo.LARGURA;
        objetos.add(criarTile(inicial, false, largura / 2.0));
        objetos.add(criarTile(inicial, true, largura * 1.5));
    }

    public List<ObjetoCenario> getObjetos() { return objetos; }
    public Ambiente getAmbiente() { return ambiente; }

    public void trocarAmbiente(Ambiente novo) {
        if (novo == ambiente || tempoTransicao > 0) return;
        proximo = novo;
        tempoTransicao = 2 * METADE_TRANSICAO;
    }

    /** Chamado a cada ciclo pelo mundo: conduz a transição (escurece, troca, clareia). */
    public void atualizar() {
        if (tempoTransicao <= 0) return;
        tempoTransicao--;
        if (tempoTransicao >= METADE_TRANSICAO) {
            definirOpacidade(255 * (tempoTransicao - METADE_TRANSICAO) / METADE_TRANSICAO);
        } else {
            if (tempoTransicao == METADE_TRANSICAO - 1) trocarTiles();
            definirOpacidade(255 * (METADE_TRANSICAO - tempoTransicao) / METADE_TRANSICAO);
        }
    }

    private void trocarTiles() {
        List<ObjetoCenario> antigos = new ArrayList<>(objetos);
        objetos.clear();
        for (int i = 0; i < antigos.size(); i++) {
            ObjetoCenario antigo = antigos.get(i);
            objetos.add(criarTile(proximo, i == 1, antigo.getPosicao()));
            mundo.removeObject(antigo);
        }
        ambiente = proximo;
    }

    private void definirOpacidade(int valor) {
        for (ObjetoCenario tile : objetos) tile.setOpacidade(valor);
    }

    private ObjetoCenario criarTile(Ambiente amb, boolean espelhado, double x) {
        GreenfootImage img = new GreenfootImage(amb.getArquivo());
        if (espelhado) img.mirrorHorizontally();
        if (amb.getEscurecimento() > 0) {
            img.setColor(new Color(0, 0, 0, amb.getEscurecimento()));
            img.fillRect(0, 0, img.getWidth(), img.getHeight());
        }
        ObjetoCenario tile = new ObjetoCenario(img);
        tile.definirPosicao(x);
        mundo.addObject(tile, (int) Math.round(x), MundoJogo.ALTURA / 2);
        return tile;
    }
}
