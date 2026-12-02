package pps.stripe;

public class StripeAPI {
    private String apiKey;

    public StripeAPI(String apiKey) {
        this.apiKey = apiKey;
        System.out.println("[Stripe] API inicializada");
    }

    public StripeResposta criarPagamento(StripeSolicitacao solicitacao) {
        System.out.println("[Stripe] Criando pagamento de " + solicitacao.getQuantia() + " "
                + solicitacao.getMoeda() + " - " + solicitacao.getDescricao());

        return new StripeResposta(true, "stripe_123", "succeeded");
    }

    public String obterStatus(String idTransacao) {
        System.out.println("[Stripe] Consultando status da transação " + idTransacao);
        return "succeeded";
    }

    public StripeResposta estornarTransacao(String idTransacao) {
        System.out.println("[Stripe] Estornando transação " + idTransacao);

        return new StripeResposta(true, idTransacao, "refunded");
    }

    public boolean validarCliente(String email, String numCartao) {
        System.out.println("[Stripe] Validando cliente " + email);
        return true;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }
}
