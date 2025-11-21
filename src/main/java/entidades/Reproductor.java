package entidades;

public class Reproductor {
    
    // Dependencia de uso: Cancion se usa como parámetro del método.
    public void reproducir(Cancion cancion) {
        System.out.println("Reproduciendo: " + cancion.getTitulo());
        System.out.println("Artista: " + cancion.getArtista().getNombre());
    }
}
