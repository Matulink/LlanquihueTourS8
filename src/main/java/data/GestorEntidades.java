package data;

import model.Registrable;
import model.GuiaTuristico;
import model.Vehiculo;
import model.ColaboradorExterno;
import java.util.ArrayList;

//Clase encargada de administrar la colección polimórfica de entidades.
public class GestorEntidades {
    // Colección genérica que almacena cualquier objeto que implemente Registrable
    private ArrayList<Registrable> listaEntidades;

    public GestorEntidades() {
        this.listaEntidades = new ArrayList<>();
    }

    // Metodo para agregar entidades a la colección
    public void agregarEntidad(Registrable entidad) {
        listaEntidades.add(entidad);
    }

    /*Recorre la colección, aplica instanceof para diferenciar el tipo
    y genera un String con toda la información para mostrarla en la GUI.*/
    public String obtenerReporteCompleto() {
        if (listaEntidades.isEmpty()) {
            return "No hay entidades registradas aún.";
        }

        StringBuilder reporte = new StringBuilder("=== REGISTRO DE ENTIDADES ===\n\n");

        // Recorrido con bucle for-each
        for (Registrable entidad : listaEntidades) {

            // USO DE INSTANCEOF: Identificamos el tipo específico de objeto en tiempo de ejecución
            if (entidad instanceof GuiaTuristico) {
                reporte.append(">> Se encontró un Guía Turístico.\n");
            } else if (entidad instanceof Vehiculo) {
                reporte.append(">> Se encontró un Vehículo de transporte.\n");
            } else if (entidad instanceof ColaboradorExterno) {
                reporte.append(">> Se encontró un Colaborador Externo.\n");
            }

            // POLIMORFISMO: Llamamos al metodo mostrarResumen() de la interfaz.
            // Dependiendo de la instancia real (Guía, Vehículo, etc.), se ejecutará su propia versión.
            reporte.append(entidad.mostrarResumen()).append("\n");
            reporte.append("--------------------------------------------------\n");
        }

        return reporte.toString();
    }
}