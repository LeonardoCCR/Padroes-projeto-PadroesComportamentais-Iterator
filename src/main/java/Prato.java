class Prato {
    private String nome;
    private double preco;

    public Prato(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getDetalhes() {
        return nome + " - R$ " + preco;
    }
}