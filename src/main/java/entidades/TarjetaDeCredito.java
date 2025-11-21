/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

public class TarjetaDeCredito {
    private String numero; 
    private String fechaVencimiento; 
    
    // Referencia para la Agregación
    private Banco banco; 
    
    // Referencia para la Asociación Bidireccional
    private Cliente cliente; 

    // Constructor para la Agregación (Banco se pasa por parámetro)
    public TarjetaDeCredito(String numero, String fechaVencimiento, Banco banco) {
        this.numero = numero;
        this.fechaVencimiento = fechaVencimiento;
        this.banco = banco; // Agregación
    }

    // Getters
    public String getNumero() { return numero; }
    public String getFechaVencimiento() { return fechaVencimiento; }
    public Banco getBanco() { return banco; }
    public Cliente getCliente() { return cliente; }

    // Implementación de la Asociación Bidireccional
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
        // Mantiene la consistencia: si el cliente no tiene esta tarjeta, la asigna
        if (cliente != null && cliente.getTarjeta() != this) {
            cliente.setTarjeta(this);
        }
    }
    
    // Setters (se omiten otros por brevedad)
    public void setBanco(Banco banco) { this.banco = banco; }
}
