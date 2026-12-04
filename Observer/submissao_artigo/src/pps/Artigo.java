package pps;

public class Artigo {
    private String titulo;
    private String autor;
    private String email;
    private String topico;

    public Artigo(String titulo, String autor, String email, String topico) {
        this.titulo = titulo;
        this.autor = autor;
        this.email = email;
        this.topico = topico;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getEmail() {
        return email;
    }

    public String getTopico() {
        return topico;
    }
}
