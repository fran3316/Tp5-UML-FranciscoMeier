package entidades;

public class EditorVideo {
    
    // Dependencia de Creación: Crea y usa una instancia de Render
    public void exportar(String formato, Proyecto proyecto) {
        
        // La clase EditorVideo crea (instancia) el Render.
        Render nuevoRender = new Render(formato, proyecto); 
        
        System.out.println("Exportando proyecto a nuevo Render:");
        System.out.println("-> Nombre del Proyecto: " + nuevoRender.getProyecto().getNombre());
        System.out.println("-> Formato de salida: " + nuevoRender.getFormato());
    }
}