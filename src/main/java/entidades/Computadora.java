/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

public class Computadora {
    private String marca; 
    private String numeroSerie; 
    
    private PlacaMadre placaMadre; // Composición
    private Propietario propietario; // Asociación Bidireccional

    // Constructor: La PlacaMadre se crea *dentro* de Computadora (Composición)
    public Computadora(String marca, String numeroSerie, String modeloPlaca, String chipsetPlaca) {
        this.marca = marca;
        this.numeroSerie = numeroSerie;
        this.placaMadre = new PlacaMadre(modeloPlaca, chipsetPlaca); 
    }

    // Getters
    public String getMarca() { return marca; }
    public String getNumeroSerie() { return numeroSerie; }
    public PlacaMadre getPlacaMadre() { return placaMadre; }
    public Propietario getPropietario() { return propietario; }

    // Implementación de la Asociación Bidireccional
    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
        // Mantiene la consistencia: si el propietario no tiene esta computadora, la asigna
        if (propietario != null && propietario.getComputadora() != this) {
            propietario.setComputadora(this);
        }
    }
}
