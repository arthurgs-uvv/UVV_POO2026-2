public class ItemMunicao extends ItemColetavel {
    public ItemMunicao() { super(Sprites.itemMunicao()); }

    @Override
    public void aplicarEfeito(Jogador jogador) {
        jogador.setMunicao(jogador.getMunicao() + 15);
    }
}
