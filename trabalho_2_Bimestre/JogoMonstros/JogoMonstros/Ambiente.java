/** Cenários do jogo, um por fase. A floresta escura reaproveita a mesma imagem, só que mais escura. */
public enum Ambiente {
    CIDADE("fundo_cidade.png", 0),
    FLORESTA("fundo_floresta.png", 0),
    FLORESTA_ESCURA("fundo_floresta.png", 110),
    MANSAO("fundo_mansao.png", 0);

    private final String arquivo;
    private final int escurecimento;

    Ambiente(String arquivo, int escurecimento) {
        this.arquivo = arquivo;
        this.escurecimento = escurecimento;
    }

    public String getArquivo() { return arquivo; }
    public int getEscurecimento() { return escurecimento; }

    public static Ambiente daFase(int fase) {
        switch (fase) {
            case 1:  return CIDADE;
            case 2:  return FLORESTA;
            case 3:  return FLORESTA_ESCURA;
            default: return MANSAO;
        }
    }
}
