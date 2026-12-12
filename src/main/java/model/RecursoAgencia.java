package model;
/* Superclase abstracta que representa un recurso genérico de la agencia.
 Aplica herencia para compartir atributos comunes. */

public abstract class RecursoAgencia implements Registrable {
    protected String id;
    protected String nombre;

    public RecursoAgencia(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    // Getters (necesarios para acceder a los atributos desde las subclases y la GUI)
    public String getId() { return id; }
    public String getNombre() { return nombre; }
}