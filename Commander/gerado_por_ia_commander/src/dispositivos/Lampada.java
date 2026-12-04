package dispositivos;

// Receiver: classe do fabricante, não pode ser modificada.
public class Lampada {
    private String local;

    public Lampada(String local) {
        this.local = local;
    }

    public void acender() {
        System.out.println("Lâmpada " + local + ": ACESA");
    }

    public void apagar() {
        System.out.println("Lâmpada " + local + ": APAGADA");
    }
}
