package pps;

import pps.adapter.StripeAdapter;

public class App {
    public static void main(String[] args) throws Exception {
        SistemaPagamento sistema = new SistemaPagamento(new StripeAdapter());

        sistema.processarPagamento(new DadosPagamento("123", 20, "dolar", "aaaaa"));

        sistema.verificarStatusTransacao("123");

        sistema.validarDadosCliente("cliente");

        sistema.estornarPagamentos("123");

    }
}
