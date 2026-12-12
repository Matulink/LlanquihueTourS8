package model;

//Subclase que representa a un colaborador externo.

public class ColaboradorExterno extends RecursoAgencia {
    private String empresa;

    public ColaboradorExterno(String id, String nombre, String empresa) {
        super(id, nombre);
        this.empresa = empresa;
    }

    @Override
    public String mostrarResumen() {
        return "[COLABORADOR] ID: " + id + " | Nombre: " + nombre + " | Empresa: " + empresa;
    }
}