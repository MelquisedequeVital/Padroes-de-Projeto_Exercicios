package dispositivos;

// Receiver: classe do fabricante, não pode ser modificada.
public class ArCondicionado {
    private int temperatura = 26;

    public void setTemperatura(int graus) {
        this.temperatura = graus;
        System.out.println("Ar-condicionado: " + graus + " °C");
    }

    public int getTemperatura() {
        return temperatura;
    }
}
