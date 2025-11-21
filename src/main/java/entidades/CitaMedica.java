package entidades;

public class CitaMedica {
    private String fecha; 
    private String hora; 
    
    // Asociación Unidireccional: CitaMédica conoce al Paciente
    private Paciente paciente; 
    
    // Asociación Unidireccional: CitaMédica conoce al Profesional
    private Profesional profesional; 

    // Constructor 
    public CitaMedica(String fecha, String hora, Paciente paciente, Profesional profesional) {
        this.fecha = fecha;
        this.hora = hora;
        this.paciente = paciente; 
        this.profesional = profesional; 
    }

    // Getters
    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
    public Paciente getPaciente() { return paciente; }
    public Profesional getProfesional() { return profesional; }

    // Setters
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
    public void setProfesional(Profesional profesional) { this.profesional = profesional; }
}
