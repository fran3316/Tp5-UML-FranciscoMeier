package entidades;

public class GeneradorQR {
    
    // Dependencia de Creación: Crea y usa una instancia de CodigoQR
    public void generar(String valor, Usuario3 usuario3) {
        
        // La clase GeneradorQR crea (instancia) el CodigoQR.
        // El constructor de CodigoQR ahora recibe un Usuario3.
        CodigoQR nuevoCodigo = new CodigoQR(valor, usuario3); 
        
        System.out.println("Generado nuevo Código QR:");
        System.out.println("-> Valor: " + nuevoCodigo.getValor());
        System.out.println("-> Asociado a: " + nuevoCodigo.getUsuario3().getNombre());
    }
}
