package pps.adapter;

import pps.DadosPagamento;

public interface ProvedorPagamento {

    public boolean processarPagamento(DadosPagamento pagamento);

    public String verificarStatusTransacao(String idTransacao);

    public boolean estornarPagamentos(String idTransacao);

    public boolean validarDadosCliente(String dadosCliente);
}
