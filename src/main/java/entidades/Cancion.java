package entidades;

public class Cancion {
    private String titulo; 
    
    // Asociación Unidireccional: Cancion conoce al Artista
    private Artista artista; 

    public Cancion(String titulo, Artista artista) {
        this.titulo = titulo;
        this.artista = artista;
    }

    public String getTitulo() { return titulo; }
    public Artista getArtista() { return artista; }
}
