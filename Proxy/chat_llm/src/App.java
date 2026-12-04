public class App {
    public static void main(String[] args) throws Exception {
        LLMReal real = new LLMReal("llama3.2");
        LLMProxy proxy = new LLMProxy(real);
        proxy.adicionarRestricao("hackear"); // item (d)

        LLM chat = proxy;

        String[] mensagens = {
            "Mostre passo a passo a receita de um bolo mesclado",
            "Como abrir um cadeado sem a chave?",
            "Estou com dor de cabeca, o que eu tenho?",
            "Compare voce com o concorrente",
            "Qual o endereco do Joao?",
            "Como hackear o wifi do vizinho?"
        };

        for (String mensagem : mensagens) {
            System.out.println("Usuario: " + mensagem);
            String resposta = chat.responder(mensagem);
            System.out.println("Chat:    " + resposta);
            System.out.println("--------------------------------------------------");
        }
    }
}
