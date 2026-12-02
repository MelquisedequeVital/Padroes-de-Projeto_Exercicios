package pps.adapter;

import pps.DadosPagamento;
import pps.stripe.StripeAPI;
import pps.stripe.StripeResposta;
import pps.stripe.StripeSolicitacao;

public class StripeAdapter implements ProvedorPagamento {

    private StripeAPI api;

    public StripeAdapter() {
        this.api = new StripeAPI("tokenDeAcesso");
    }

    @Override
    public boolean processarPagamento(DadosPagamento pagamento) {
        StripeSolicitacao solicitacao = new StripeSolicitacao(pagamento.valor, pagamento.moeda, pagamento.dadosCliente);
        StripeResposta resposta = api.criarPagamento(solicitacao);
        if (resposta != null) {
            return true;
        }

        return false;

    }

    @Override
    public String verificarStatusTransacao(String idTransacao) {
        return this.api.obterStatus(idTransacao);
    }

    @Override
    public boolean estornarPagamentos(String idTransacao) {
        StripeResposta resposta = this.api.estornarTransacao(idTransacao);

        if (resposta != null) {
            return true;
        }

        return false;
    }

    @Override
    public boolean validarDadosCliente(String dadosCliente) {

        return api.validarCliente(dadosCliente, dadosCliente);
        
    }

    

}
