package pps;

import java.util.HashMap;
import java.util.Map;

public class ServicoEstatisticas implements ObservadorSubmissao {
    private int totalArtigos = 0;
    private Map<String, Integer> artigosPorTopico = new HashMap<>();

    @Override
    public void atualizar(Artigo artigo) {
        totalArtigos++;
        artigosPorTopico.merge(artigo.getTopico(), 1, Integer::sum);
        System.out.println("[ESTATISTICAS] Submissao registrada. Total: " + totalArtigos
                + " | Topico \"" + artigo.getTopico() + "\": " + getTotalPorTopico(artigo.getTopico()));
    }

    public int getTotalArtigos() {
        return totalArtigos;
    }

    public int getTotalPorTopico(String topico) {
        return artigosPorTopico.getOrDefault(topico, 0);
    }
}
