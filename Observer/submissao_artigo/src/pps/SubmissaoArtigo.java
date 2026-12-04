package pps;

import java.util.ArrayList;
import java.util.List;

public class SubmissaoArtigo {
    private List<ObservadorSubmissao> observadores = new ArrayList<>();

    public void adicionarObservador(ObservadorSubmissao o) {
        observadores.add(o);
    }

    public void removerObservador(ObservadorSubmissao o) {
        observadores.remove(o);
    }

    public void submeter(Artigo artigo) {
        System.out.println("\nArtigo submetido: " + artigo.getTitulo());
        notificarObservadores(artigo);
    }

    private void notificarObservadores(Artigo artigo) {
        for (ObservadorSubmissao o : observadores) {
            o.atualizar(artigo);
        }
    }
}
