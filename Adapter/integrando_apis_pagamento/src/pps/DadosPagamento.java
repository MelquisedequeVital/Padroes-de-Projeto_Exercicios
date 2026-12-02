package pps;

public class DadosPagamento {
    public String idPedido;
    public double valor;
    public String moeda;
    public String dadosCliente;

    public DadosPagamento(String id, double valor, String moeda, String cliente) {
        this.idPedido = id;
        this.valor = valor;
        this.moeda = moeda;
        this.dadosCliente = cliente;
    }

    public String getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(String idPedido) {
        this.idPedido = idPedido;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getMoeda() {
        return moeda;
    }

    public void setMoeda(String moeda) {
        this.moeda = moeda;
    }

    public String getDadosCliente() {
        return dadosCliente;
    }

    public void setDadosCliente(String dadosCliente) {
        this.dadosCliente = dadosCliente;
    }
}
