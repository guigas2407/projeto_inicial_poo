package models;

public class Serie extends Midia {
    private int temporadas;

    public Serie(String titulo, int anoLancamento, int temporadas) {
        super(titulo, anoLancamento);
        this.temporadas = temporadas;
    }

    @Override
    public void exibirDetalhes() {
        System.out.printf("[ID: %d] SÉRIE: %s (%d) - Temporadas: %d\n", 
            getId(), getTitulo(), getAnoLancamento(), temporadas);
    }

    public int getTemporadas() { return temporadas; }
    public void setTemporadas(int temporadas) { this.temporadas = temporadas; }
}