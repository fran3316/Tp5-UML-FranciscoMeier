/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

public class Conductor {
    private String nombre; 
    private String licencia; 
    
    // Referencia para la Asociación Bidireccional
    private Vehiculo vehiculo; 

    public Conductor(String nombre, String licencia) {
        this.nombre = nombre;
        this.licencia = licencia;
    }

    public String getNombre() { return nombre; }
    public String getLicencia() { return licencia; }
    public Vehiculo getVehiculo() { return vehiculo; }

    // Implementación de la Asociación Bidireccional
    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
        // Mantiene la consistencia: si el vehículo no tiene este conductor, lo asigna
        if (vehiculo != null && vehiculo.getConductor() != this) {
            vehiculo.setConductor(this);
        }
    }
}
