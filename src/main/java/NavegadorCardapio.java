class NavegadorCardapio implements IteratorPratos {
    private CardapioDoDia cardapioConcreto;
    private int indiceAtual = 0;

    // Recebe a referência do ConcreteAggregate (this) pelo construtor

    public NavegadorCardapio(CardapioDoDia cardapioConcreto) {
        this.cardapioConcreto = cardapioConcreto;
    }

    @Override
    public void first() {
        indiceAtual = 0;
    }

    @Override
    public void next() {
        indiceAtual++;
    }

    @Override
    public boolean isDone() {
        return indiceAtual >= cardapioConcreto.getQuantidade();
    }

    @Override
    public Prato currentItem() {
        if (isDone()) {
            return null;
        }
        return cardapioConcreto.obterPrato(indiceAtual);
    }
}
