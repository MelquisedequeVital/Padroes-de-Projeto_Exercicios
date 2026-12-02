package pps;

import pps.adapter.ProvedorPagamento;

public class SistemaPagamento {
    private ProvedorPagamento provedor;

    public SistemaPagamento(ProvedorPagamento provedor){
        this.provedor = provedor;
    }

    public boolean processarPagamento(DadosPagamento pagamento){
        return this.provedor.processarPagamento(pagamento);
    };

    public String verificarStatusTransacao(String idTransacao){
        return this.provedor.verificarStatusTransacao(idTransacao);
    };

    public boolean estornarPagamentos(String idTransacao){
        return this.provedor.estornarPagamentos(idTransacao);
    };

    public boolean validarDadosCliente(String dadosCliente){
        return this.provedor.validarDadosCliente(dadosCliente);
    };
}
