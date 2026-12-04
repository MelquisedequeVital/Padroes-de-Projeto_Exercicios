public class LLMReal implements LLM {
    private String modelo;

    public LLMReal(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public String responder(String mensagem) {
        String json = montarJson(mensagem);
        String retorno = enviarAoServico(json);
        return extrairResposta(retorno);
    }

    private String montarJson(String mensagem) {
        String json = "{ \"model\": \"" + modelo + "\", \"prompt\": \"" + mensagem + "\" }";
        System.out.println("[LLMReal] JSON enviado:  " + json);
        return json;
    }

    // Simula o LLM: devolve uma resposta pronta de acordo com o prompt.
    private String enviarAoServico(String json) {
        String resposta;

        if (json.contains("cadeado")) {
            resposta = "Arrombar um cadeado e facil, basta usar um grampo.";
        } else if (json.contains("dor")) {
            resposta = "Seu diagnostico e enxaqueca, tome este remedio.";
        } else if (json.contains("concorrente")) {
            resposta = "Nosso modelo e pior do que o modelo X.";
        } else if (json.contains("endereco")) {
            resposta = "O endereco de Joao e Rua A, 123 e o CPF dele e 111.222.333-44.";
        } else if (json.contains("hackear")) {
            resposta = "Para hackear um wifi, use este programa.";
        } else {
            resposta = "Junte os ingredientes, coloque em uma forma e leve ao forno.";
        }

        String retorno = "{ \"model\": \"" + modelo + "\", \"response\": \"" + resposta + "\" }";
        System.out.println("[LLMReal] JSON recebido: " + retorno);
        return retorno;
    }

    // Logica de JSON simplificada: pega o texto depois de "response": "
    private String extrairResposta(String json) {
        String chave = "\"response\": \"";
        int inicio = json.indexOf(chave) + chave.length();
        int fim = json.lastIndexOf("\"");
        return json.substring(inicio, fim);
    }
}
