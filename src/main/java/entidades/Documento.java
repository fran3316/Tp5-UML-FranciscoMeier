/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

public class Documento {
    private String titulo; 
    private String contenido; 
    
    private FirmaDigital firmaDigital; // Composición

    // Constructor: Ahora recibe un objeto Usuario2
    public Documento(String titulo, String contenido, String codigoHashFirma, String fechaFirma, Usuario2 usuarioFirmante) {
        this.titulo = titulo;
        this.contenido = contenido;
        // Composición: La FirmaDigital se crea dentro del Documento, usando el objeto Usuario2
        this.firmaDigital = new FirmaDigital(codigoHashFirma, fechaFirma, usuarioFirmante); 
    }

    // Getters
    public String getTitulo() { return titulo; }
    public String getContenido() { return contenido; }
    public FirmaDigital getFirmaDigital() { return firmaDigital; }

    // Setters (se omiten otros por brevedad)
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setContenido(String contenido) { this.contenido = contenido; }
}
