package entidades;

public class Render {
    private String formato; 
    
    // Asociación Unidireccional: Render conoce al Proyecto
    private Proyecto proyecto; 

    public Render(String formato, Proyecto proyecto) {
        this.formato = formato;
        this.proyecto = proyecto;
    }

    public String getFormato() { return formato; }
    public Proyecto getProyecto() { return proyecto; }
    // Setters omitidos por brevedad
}
