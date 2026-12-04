package comandos;

import dispositivos.ArCondicionado;

// ConcreteCommand
public class TemperaturaComando implements Comando {
    private ArCondicionado ar;
    private int graus;
    private int grausAnterior;

    public TemperaturaComando(ArCondicionado ar, int graus) {
        this.ar = ar;
        this.graus = graus;
    }

    @Override
    public void executar() {
        grausAnterior = ar.getTemperatura();
        ar.setTemperatura(graus);
    }

    @Override
    public void desfazer() {
        ar.setTemperatura(grausAnterior);
    }
}
