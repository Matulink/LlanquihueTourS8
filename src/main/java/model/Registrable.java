package model;
//Interfaz que define el contrato común para todas las entidades gestionables.

public interface Registrable {
    // Metodo abstracto que debe ser implementado por todas las clases.
    // Se retorna un String para facilitar la visualización en la interfaz gráfica (JFrame).
    String mostrarResumen();
}
