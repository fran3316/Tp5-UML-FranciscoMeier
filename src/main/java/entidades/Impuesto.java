package entidades;

public class Impuesto {
    private double monto; 
    
    // Asociación Unidireccional: Impuesto conoce al Contribuyente
    private Contribuyente contribuyente; 

    public Impuesto(double monto, Contribuyente contribuyente) {
        this.monto = monto;
        this.contribuyente = contribuyente;
    }

    public double getMonto() { return monto; }
    public Contribuyente getContribuyente() { return contribuyente; }
}
