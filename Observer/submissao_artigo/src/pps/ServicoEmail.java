package pps;

public class ServicoEmail implements ObservadorSubmissao {

    @Override
    public void atualizar(Artigo artigo) {
        System.out.println("[EMAIL] Para: " + artigo.getEmail());
        System.out.println("[EMAIL] Prezado(a) " + artigo.getAutor()
                + ", agradecemos o envio do seu artigo intitulado " + artigo.getTitulo());
    }
}
