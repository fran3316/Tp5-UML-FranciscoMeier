/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

public class Libro {
    private String titulo; 
    private String isbn; 
    
    // Asociación Unidireccional: Libro conoce a Autor
    private Autor autor; 
    
    // Agregación: Libro conoce a Editorial
    private Editorial editorial; 

    // Constructor para la Agregación (Editorial se pasa por parámetro)
    public Libro(String titulo, String isbn, Autor autor, Editorial editorial) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor; 
        this.editorial = editorial; // Agregación
    }

    // Getters
    public String getTitulo() { return titulo; }
    public String getIsbn() { return isbn; }
    public Autor getAutor() { return autor; }
    public Editorial getEditorial() { return editorial; }

    // Setters (se omiten por brevedad, excepto los de relación)
    public void setAutor(Autor autor) { this.autor = autor; }
    public void setEditorial(Editorial editorial) { this.editorial = editorial; }
}