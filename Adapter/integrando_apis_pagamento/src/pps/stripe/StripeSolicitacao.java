package pps.stripe;

public class StripeSolicitacao {
    public double quantia;
    public String moeda;
    public String descricao;

    public StripeSolicitacao(double quantia, String moeda, String descricao) {
        this.quantia = quantia;
        this.moeda = moeda;
        this.descricao = descricao;
    }

    public double getQuantia() {
        return quantia;
    }

    public void setQuantia(double quantia) {
        this.quantia = quantia;
    }

    public String getMoeda() {
        return moeda;
    }

    public void setMoeda(String moeda) {
        this.moeda = moeda;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
