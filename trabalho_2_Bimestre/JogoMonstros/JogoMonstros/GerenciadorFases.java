import greenfoot.*;

/**
 * Delegação/Composição: controla fases, geração de inimigos e vitória.
 * Fases 1-3: abates para avançar | Fase 4: Boss (vitória ao derrotá-lo).
 */
public class GerenciadorFases {
    public static final int TOTAL_FASES = 4;
    private static final int[] META_ABATES = { 8, 12, 16, 1 };
    private static final int[] MAX_SIMULTANEOS = { 3, 4, 5, 3 };
    private static final int[] INTERVALO_SPAWN = { 110, 85, 65, 220 };

    private final MundoJogo mundo;
    private int faseAtual;
    private int abatesNaFase;
    private int recargaSpawn;
    private boolean bossGerado;

    public GerenciadorFases(MundoJogo mundo) {
        this.mundo = mundo;
        this.faseAtual = 1;
        this.recargaSpawn = 60;
    }

    public int getFaseAtual() { return faseAtual; }
    public int getAbatesNaFase() { return abatesNaFase; }

    public void atualizar() {
        if (faseAtual == TOTAL_FASES && !bossGerado) {
            gerar(new Boss());
            bossGerado = true;
        }
        if (recargaSpawn > 0) { recargaSpawn--; return; }
        if (mundo.getObjects(Inimigo.class).size() >= MAX_SIMULTANEOS[faseAtual - 1]) return;
        gerar(sortearInimigo());
        recargaSpawn = INTERVALO_SPAWN[faseAtual - 1];
    }

    private void gerar(Inimigo inimigo) {
        int x = MundoJogo.LARGURA + inimigo.getImage().getWidth() / 2 + 10;
        mundo.addObject(inimigo, x, inimigo.getYInicial());   // polimorfismo: cada tipo informa seu Y
    }

    private Inimigo sortearInimigo() {
        int r = Greenfoot.getRandomNumber(100);
        switch (faseAtual) {
            case 1:  return new InimigoNormal();
            case 2:  return r < 55 ? new InimigoNormal() : new InimigoRapido();
            case 3:  return r < 40 ? new InimigoNormal() : (r < 70 ? new InimigoRapido() : new InimigoVoador());
            default: return r < 50 ? new InimigoNormal() : new InimigoRapido();
        }
    }

    public void registrarAbate(Inimigo inimigo) {
        if (inimigo.isChefe()) { mundo.terminarJogo(true); return; }
        abatesNaFase++;
        if (faseAtual < TOTAL_FASES && abatesNaFase >= META_ABATES[faseAtual - 1]) avancarFase();
    }

    private void avancarFase() {
        faseAtual++;
        abatesNaFase = 0;
        recargaSpawn = 150;
        mundo.getCenario().trocarAmbiente(Ambiente.daFase(faseAtual));
        mundo.getHud().mostrarAviso(faseAtual == TOTAL_FASES ? "CUIDADO: BOSS!" : "FASE " + faseAtual);
    }
}
