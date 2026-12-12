package model;
//Subclase que representa un Vehículo de la agencia.

public class Vehiculo extends RecursoAgencia {
    private String patente;
    private int capacidad;

    public Vehiculo(String id, String nombre, String patente, int capacidad) {
        super(id, nombre);
        this.patente = patente;
        this.capacidad = capacidad;
    }

    @Override
    public String mostrarResumen() {
        return "[VEHÍCULO] ID: " + id + " | Modelo: " + nombre + " | Patente: " + patente + " | Capacidad: " + capacidad + " pasajeros";
    }
}
