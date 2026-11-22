public class ItemVida extends ItemColetavel {
    public ItemVida() { super(Sprites.itemVida()); }

    @Override
    public void aplicarEfeito(Jogador jogador) {
        jogador.setVida(jogador.getVida() + 30);        // setVida valida o limite máximo
    }
}
