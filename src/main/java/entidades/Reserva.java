package entidades;

public class Reserva {
    private String fecha; 
    private String hora; 
    
    // Asociación Unidireccional: Reserva conoce a Cliente2
    private Cliente2 cliente2; 
    
    // Agregación: Reserva conoce a la Mesa
    private Mesa mesa; 

    // Constructor 
    public Reserva(String fecha, String hora, Cliente2 cliente2, Mesa mesa) {
        this.fecha = fecha;
        this.hora = hora;
        this.cliente2 = cliente2; // Referencia a Cliente2
        this.mesa = mesa; // Agregación
    }

    // Getters
    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
    public Cliente2 getCliente2() { return cliente2; } 
    public Mesa getMesa() { return mesa; }

    // Setters
    public void setCliente2(Cliente2 cliente2) { this.cliente2 = cliente2; } 
    public void setMesa(Mesa mesa) { this.mesa = mesa; }
}
