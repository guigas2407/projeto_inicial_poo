package services;

import models.Midia;
import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    private List<Midia> midias;
    private int contadorId;

    public Catalogo() {
        this.midias = new ArrayList<>();
        this.contadorId = 1; // Auto-incremento simples
    }

    // CREATE
    public void adicionarMidia(Midia midia) {
        midia.setId(contadorId++);
        midias.add(midia);
        System.out.println("✅ Mídia adicionada com sucesso!");
    }

    // READ
    public void listarMidias() {
        if (midias.isEmpty()) {
            System.out.println("O catálogo está vazio.");
            return;
        }
        System.out.println("\n--- LISTA DE MÍDIAS ---");
        // Laço de repetição (For-each)
        for (Midia m : midias) {
            m.exibirDetalhes();
        }
    }

    // UPDATE
    public void atualizarMidia(int id, String novoTitulo, int novoAno) {
        Midia midia = buscarPorId(id);
        if (midia != null) {
            midia.setTitulo(novoTitulo);
            midia.setAnoLancamento(novoAno);
            System.out.println("✅ Mídia atualizada com sucesso!");
        } else {
            System.out.println("❌ Mídia não encontrada.");
        }
    }

    // DELETE
    public void removerMidia(int id) {
        Midia midia = buscarPorId(id);
        if (midia != null) {
            midias.remove(midia);
            System.out.println("✅ Mídia removida com sucesso!");
        } else {
            System.out.println("❌ Mídia não encontrada.");
        }
    }

    // Função auxiliar (Busca)
    private Midia buscarPorId(int id) {
        for (Midia m : midias) {
            if (m.getId() == id) { // Estrutura condicional
                return m;
            }
        }
        return null;
    }
}