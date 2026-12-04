import comandos.LigarLuzComando;
import comandos.TemperaturaComando;
import dispositivos.ArCondicionado;
import dispositivos.Lampada;
import painel.Painel;

// Client
public class App {
    public static void main(String[] args) {
        Lampada sala = new Lampada("sala");
        ArCondicionado ar = new ArCondicionado();

        Painel painel = new Painel();
        painel.setComando(0, new LigarLuzComando(sala));
        painel.setComando(1, new TemperaturaComando(ar, 22));

        painel.pressionar(0);
        painel.pressionar(1);
        painel.desfazer();
    }
}
