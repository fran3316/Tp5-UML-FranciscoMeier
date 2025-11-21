package entidades;

public class Vehiculo {
    private String patente; // Atributo solicitado
    private String modelo; // Atributo solicitado
    
    private Motor motor; // Agregación
    private Conductor conductor; // Asociación Bidireccional

    // Constructor para la Agregación (Motor se pasa por parámetro)
    public Vehiculo(String patente, String modelo, Motor motor) {
        this.patente = patente;
        this.modelo = modelo;
        this.motor = motor; 
    }

    // Getters
    public String getPatente() { return patente; }
    public String getModelo() { return modelo; }
    public Motor getMotor() { return motor; }
    public Conductor getConductor() { return conductor; }

    // Implementación de la Asociación Bidireccional
    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
        // Mantiene la consistencia: si el conductor no tiene este vehículo, lo asigna
        if (conductor != null && conductor.getVehiculo() != this) {
            conductor.setVehiculo(this);
        }
    }
}
