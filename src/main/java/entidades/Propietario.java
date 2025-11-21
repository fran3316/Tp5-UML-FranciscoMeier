/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

public class Propietario {
    private String nombre; 
    private String dni; 
    
    // Referencia para la Asociación Bidireccional
    private Computadora computadora; 

    public Propietario(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() { return nombre; }
    public String getDni() { return dni; }
    public Computadora getComputadora() { return computadora; }

    // Implementación de la Asociación Bidireccional
    public void setComputadora(Computadora computadora) {
        this.computadora = computadora;
        // Mantiene la consistencia: si la computadora no tiene este propietario, lo asigna
        if (computadora != null && computadora.getPropietario() != this) {
            computadora.setPropietario(this);
        }
    }
}
