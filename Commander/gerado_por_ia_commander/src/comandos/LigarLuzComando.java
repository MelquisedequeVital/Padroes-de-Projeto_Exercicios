package comandos;

import dispositivos.Lampada;

// ConcreteCommand
public class LigarLuzComando implements Comando {
    private Lampada lampada;

    public LigarLuzComando(Lampada lampada) {
        this.lampada = lampada;
    }

    @Override
    public void executar() {
        lampada.acender();
    }

    @Override
    public void desfazer() {
        lampada.apagar();
    }
}
