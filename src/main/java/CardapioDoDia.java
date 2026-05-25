
class CardapioDoDia implements Cardapio {

    private Prato[] pratos;
    private int quantidade = 0;

    public CardapioDoDia(int tamanhoMaximo) {
        this.pratos = new Prato[tamanhoMaximo];
    }

    public void adicionarPrato(String nome, double preco) {
        if (quantidade < pratos.length) {
            pratos[quantidade] = new Prato(nome, preco);
            quantidade++;
        }
    }

    public Prato obterPrato(int indice) {
        return pratos[indice];
    }

    public int getQuantidade() {
        return quantidade;
    }

    @Override
    public IteratorPratos createIterator() {
        return new NavegadorCardapio(this);
    }
}