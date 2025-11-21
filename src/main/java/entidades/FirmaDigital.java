package entidades;

public class FirmaDigital {
    private String codigoHash; 
    private String fecha;
    
    // Referencia actualizada a Usuario2
    private Usuario2 usuario2; // Agregación: La FirmaDigital es de un Usuario2

    // Constructor: El Usuario2 se pasa por parámetro (Agregación)
    public FirmaDigital(String codigoHash, String fecha, Usuario2 usuario2) {
        this.codigoHash = codigoHash;
        this.fecha = fecha;
        this.usuario2 = usuario2; 
    }

    public String getCodigoHash() { return codigoHash; }
    public void setCodigoHash(String codigoHash) { this.codigoHash = codigoHash; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public Usuario2 getUsuario2() { return usuario2; }
    public void setUsuario2(Usuario2 usuario2) { this.usuario2 = usuario2; }
}