package entidades;

public class Titular2 {
    private String nombre;
    private String dni;
    private CuentaBancaria cuenta; // Referencia para la Asociación Bidireccional

    // Constructor...
    public Titular2(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    // ⭐⭐ ¡ESTOS GETTER Y SETTER SON FUNDAMENTALES! ⭐⭐
    public CuentaBancaria getCuentaBancaria() { return cuenta; } // <-- ¡Asegúrate de que este exista!
    
    public void setCuentaBancaria(CuentaBancaria cuenta) { // <-- ¡Asegúrate de que este exista!
        this.cuenta = cuenta;
        // Lógica bidireccional: Mantiene la consistencia.
        if (cuenta != null && cuenta.getTitular2() != this) {
            cuenta.setTitular2(this);
        }
    }
    // ... otros getters y setters...
}
