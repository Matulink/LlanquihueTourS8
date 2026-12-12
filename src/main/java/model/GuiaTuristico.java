package model;
//Subclase que representa a un Guía Turístico.

public class GuiaTuristico extends RecursoAgencia {
    private String idioma;

    public GuiaTuristico(String id, String nombre, String idioma) {
        super(id, nombre); // Llamada al constructor de la superclase
        this.idioma = idioma;
    }

    @Override
    public String mostrarResumen() {
        // Personalización del mensaje según el tipo de entidad
        return "[GUÍA] ID: " + id + " | Nombre: " + nombre + " | Idioma: " + idioma;
    }
}
