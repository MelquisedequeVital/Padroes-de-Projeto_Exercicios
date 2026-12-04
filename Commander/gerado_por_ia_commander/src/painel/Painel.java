package painel;

import comandos.Comando;

// Invoker: só conhece a interface Comando, nunca os dispositivos.
public class Painel {
    private Comando[] botoes = new Comando[4];
    private Comando ultimo;

    public void setComando(int slot, Comando c) {
        botoes[slot] = c;
    }

    public void pressionar(int slot) {
        System.out.println(">> Botão " + (slot + 1) + " pressionado");
        if (botoes[slot] == null) {
            System.out.println("(botão sem ação)");
            return;
        }
        botoes[slot].executar();
        ultimo = botoes[slot];
    }

    public void desfazer() {
        System.out.println(">> Desfazer");
        if (ultimo != null) {
            ultimo.desfazer();
            ultimo = null;
        }
    }
}
