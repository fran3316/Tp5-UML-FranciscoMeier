package entidades;

public class CodigoQR {
    private String valor;
    
    // Asociación Unidireccional: CódigoQR conoce al Usuario3
    private Usuario3 usuario3; 

    public CodigoQR(String valor, Usuario3 usuario3) {
        this.valor = valor;
        this.usuario3 = usuario3;
    }

    public String getValor() { return valor; }
    public Usuario3 getUsuario3() { return usuario3; }
    // Setters omitidos por brevedad
}
