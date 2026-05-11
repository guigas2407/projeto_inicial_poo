package models;

public class Filme extends Midia {
    private String diretor;

    public Filme(String titulo, int anoLancamento, String diretor) {
        super(titulo, anoLancamento); // Chama o construtor da classe pai
        this.diretor = diretor;
    }

    @Override
    public void exibirDetalhes() {
        System.out.printf("[ID: %d] FILME: %s (%d) - Diretor: %s\n", 
            getId(), getTitulo(), getAnoLancamento(), diretor);
    }

    public String getDiretor() { return diretor; }
    public void setDiretor(String diretor) { this.diretor = diretor; }
}