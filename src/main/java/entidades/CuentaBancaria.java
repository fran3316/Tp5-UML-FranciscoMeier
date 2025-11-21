package entidades;

public class CuentaBancaria {
    private String cbu; 
    private double saldo; 
    
    private ClaveSeguridad claveSeguridad; // Composición
    private Titular2 titular2; // Asociación Bidireccional

    // Constructor ACTUALIZADO: Acepta Titular2 como parámetro.
    public CuentaBancaria(String cbu, double saldo, String codigoClave, String fechaModificacionClave, Titular2 titular) {
        this.cbu = cbu;
        this.saldo = saldo;
        this.claveSeguridad = new ClaveSeguridad(codigoClave, fechaModificacionClave); 
        this.titular2 = titular; // 1. Asigna el Titular2 al atributo de CuentaBancaria
        
        // 2. Establece la bidireccionalidad: Llama al setter del Titular2.
        // La variable 'titular' es el parámetro que estamos usando en este constructor.
        if (titular != null && titular.getCuentaBancaria() != this) {
            titular.setCuentaBancaria(this);
        }
    }

    // Getters
    public String getCbu() { return cbu; }
    public double getSaldo() { return saldo; }
    public ClaveSeguridad getClaveSeguridad() { return claveSeguridad; }
    
    // Getter esencial para la bidireccionalidad (Titular2 necesita llamarlo)
    public Titular2 getTitular2() { return titular2; }

    // Implementación de la Asociación Bidireccional (Setter)
    public void setTitular2(Titular2 titular2) {
        this.titular2 = titular2;
        // Mantiene la consistencia: Si el Titular2 no tiene esta cuenta, la asigna.
        if (titular2 != null && titular2.getCuentaBancaria() != this) {
            titular2.setCuentaBancaria(this);
        }
    }
    
    // Setters simples
    public void setCbu(String cbu) { this.cbu = cbu; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
}
