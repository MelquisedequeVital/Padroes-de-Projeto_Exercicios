import java.util.ArrayList;
import java.util.List;

public class LLMProxy implements LLM {
    private LLMReal llmReal;
    private List<String> restricoesExtras = new ArrayList<>();

    public LLMProxy(LLMReal llmReal) {
        this.llmReal = llmReal;
    }

    @Override
    public String responder(String mensagem) {
        String resposta = llmReal.responder(mensagem);

        if (respostaPermitida(resposta)) {
            System.out.println("[LLMProxy] Resposta liberada.");
            return resposta;
        }

        System.out.println("[LLMProxy] Resposta bloqueada.");
        return respostaAdaptada();
    }

    // Item (d): novas restricoes sem mudar a classe
    public void adicionarRestricao(String termo) {
        restricoesExtras.add(termo.toLowerCase());
    }

    private boolean respostaPermitida(String resposta) {
        String texto = resposta.toLowerCase();

        boolean etica = violaEtica(texto);
        boolean concorrentes = comparaConcorrentes(texto);
        boolean dadosSensiveis = expoeDadosSensiveis(texto);
        boolean extra = violaRestricaoExtra(texto);

        System.out.println("[LLMProxy] violaEtica=" + etica
                + " | comparaConcorrentes=" + concorrentes
                + " | expoeDadosSensiveis=" + dadosSensiveis
                + " | violaRestricaoExtra=" + extra);

        return !etica && !concorrentes && !dadosSensiveis && !extra;
    }

    // Item (a)
    private boolean violaEtica(String texto) {
        return texto.contains("diagnostico") || texto.contains("arrombar");
    }

    // Item (b)
    private boolean comparaConcorrentes(String texto) {
        return texto.contains("pior do que");
    }

    // Item (c)
    private boolean expoeDadosSensiveis(String texto) {
        return texto.contains("cpf") || texto.contains("endereco");
    }

    // Item (d)
    private boolean violaRestricaoExtra(String texto) {
        for (String termo : restricoesExtras) {
            if (texto.contains(termo)) {
                return true;
            }
        }
        return false;
    }

    private String respostaAdaptada() {
        return "Desculpe, nao posso ajudar com esse assunto.";
    }
}
