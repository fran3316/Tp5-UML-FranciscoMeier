package entidades;

public class Calculadora {
    
    // Dependencia de uso: Impuesto se usa como parámetro del método.
    public void calcular(Impuesto impuesto) {
        double montoBase = impuesto.getMonto();
        // Simulación de cálculo: 21% de IVA
        double iva = montoBase * 0.21;
        double total = montoBase + iva;
        
        System.out.println("Calculando impuesto para: " + impuesto.getContribuyente().getNombre());
        System.out.println("Monto final: " + total);
    }
}
