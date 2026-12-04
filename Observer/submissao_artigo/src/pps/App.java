package pps;

public class App {
    public static void main(String[] args) throws Exception {
        SubmissaoArtigo submissao = new SubmissaoArtigo();

        ServicoEmail email = new ServicoEmail();
        ServicoEstatisticas estatisticas = new ServicoEstatisticas();

        submissao.adicionarObservador(email);
        submissao.adicionarObservador(estatisticas);

        submissao.submeter(new Artigo(
                "Aplicação de Padrões de Projeto em Sistemas de Avaliação",
                "Paulo Pontes", "paulo.pontes@email.com", "engenharia de software"));

        submissao.submeter(new Artigo(
                "Redes Neurais para Classificação de Textos",
                "Maria Souza", "maria.souza@email.com", "inteligência artificial"));

        submissao.submeter(new Artigo(
                "Aprendizado por Reforço em Jogos",
                "João Lima", "joao.lima@email.com", "inteligência artificial"));

        System.out.println("\n===== INDICADORES =====");
        System.out.println("Total de artigos submetidos: " + estatisticas.getTotalArtigos());
        System.out.println("Artigos em \"inteligência artificial\": "
                + estatisticas.getTotalPorTopico("inteligência artificial"));
        System.out.println("Artigos em \"engenharia de software\": "
                + estatisticas.getTotalPorTopico("engenharia de software"));
    }
}
