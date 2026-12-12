package ui;

import data.GestorEntidades;
import model.GuiaTuristico;
import model.Vehiculo;
import model.ColaboradorExterno;

import javax.swing.*;
import java.awt.*;

/*Clase que contiene la interfaz gráfica (JFrame)
 *Utiliza un diseño de dos columnas: formularios a la izquierda y reporte a la derecha.*/
public class Graficos extends JFrame {

    private GestorEntidades gestor;

    // Componentes Guía
    private JTextField txtIdGuia, txtNombreGuia, txtIdioma;
    // Componentes Vehículo
    private JTextField txtIdVehiculo, txtNombreVehiculo, txtPatente, txtCapacidad;
    // Componentes Colaborador
    private JTextField txtIdColab, txtNombreColab, txtEmpresa;
    // Área de reporte
    private JTextArea areaReporte;

    public Graficos() {
        gestor = new GestorEntidades();
        configurarVentana();
        initComponents();
    }

    private void configurarVentana() {
        setTitle("Llanquihue Tour - Gestión de Entidades");
        setSize(950, 600); // Ventana más ancha para las dos columnas
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10)); // Márgenes entre paneles
    }

    private void initComponents() {

        // PANEL IZQUIERDO: Formularios apilados
        JPanel panelIzquierdo = new JPanel();
        panelIzquierdo.setLayout(new BoxLayout(panelIzquierdo, BoxLayout.Y_AXIS));
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- Formulario Guía ---
        JPanel panelGuia = new JPanel(new GridLayout(4, 2, 5, 5));
        panelGuia.setBorder(BorderFactory.createTitledBorder("Registrar Guía Turístico"));
        txtIdGuia = new JTextField(); txtNombreGuia = new JTextField(); txtIdioma = new JTextField();
        JButton btnGuardarGuia = new JButton("Guardar Guía");

        panelGuia.add(new JLabel("ID:")); panelGuia.add(txtIdGuia);
        panelGuia.add(new JLabel("Nombre:")); panelGuia.add(txtNombreGuia);
        panelGuia.add(new JLabel("Idioma:")); panelGuia.add(txtIdioma);
        panelGuia.add(new JLabel("")); panelGuia.add(btnGuardarGuia);

        // --- Formulario Vehículo ---
        JPanel panelVehiculo = new JPanel(new GridLayout(5, 2, 5, 5));
        panelVehiculo.setBorder(BorderFactory.createTitledBorder("Registrar Vehículo"));
        txtIdVehiculo = new JTextField(); txtNombreVehiculo = new JTextField();
        txtPatente = new JTextField(); txtCapacidad = new JTextField();
        JButton btnGuardarVehiculo = new JButton("Guardar Vehículo");

        panelVehiculo.add(new JLabel("ID:")); panelVehiculo.add(txtIdVehiculo);
        panelVehiculo.add(new JLabel("Modelo:")); panelVehiculo.add(txtNombreVehiculo);
        panelVehiculo.add(new JLabel("Patente:")); panelVehiculo.add(txtPatente);
        panelVehiculo.add(new JLabel("Capacidad:")); panelVehiculo.add(txtCapacidad);
        panelVehiculo.add(new JLabel("")); panelVehiculo.add(btnGuardarVehiculo);

        // --- Formulario Colaborador ---
        JPanel panelColab = new JPanel(new GridLayout(4, 2, 5, 5));
        panelColab.setBorder(BorderFactory.createTitledBorder("Registrar Colaborador Externo"));
        txtIdColab = new JTextField(); txtNombreColab = new JTextField(); txtEmpresa = new JTextField();
        JButton btnGuardarColab = new JButton("Guardar Colaborador");

        panelColab.add(new JLabel("ID:")); panelColab.add(txtIdColab);
        panelColab.add(new JLabel("Nombre:")); panelColab.add(txtNombreColab);
        panelColab.add(new JLabel("Empresa:")); panelColab.add(txtEmpresa);
        panelColab.add(new JLabel("")); panelColab.add(btnGuardarColab);

        // Agregar formularios al panel izquierdo con separación
        panelIzquierdo.add(panelGuia);
        panelIzquierdo.add(Box.createVerticalStrut(10)); // Espacio
        panelIzquierdo.add(panelVehiculo);
        panelIzquierdo.add(Box.createVerticalStrut(10)); // Espacio
        panelIzquierdo.add(panelColab);


        // PANEL DERECHO: Área de Reporte
        JPanel panelDerecho = new JPanel(new BorderLayout(5, 5));
        panelDerecho.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelDerecho.setBorder(BorderFactory.createTitledBorder("Registros Actuales"));

        areaReporte = new JTextArea();
        areaReporte.setEditable(false);
        areaReporte.setFont(new Font("Monospaced", Font.PLAIN, 13)); // Fuente monoespaciada para mejor legibilidad

        JButton btnActualizarReporte = new JButton("Actualizar / Mostrar Reporte");
        btnActualizarReporte.setFont(new Font("Arial", Font.BOLD, 14));
        btnActualizarReporte.setPreferredSize(new Dimension(0, 40)); // Botón más grande

        panelDerecho.add(new JScrollPane(areaReporte), BorderLayout.CENTER);
        panelDerecho.add(btnActualizarReporte, BorderLayout.SOUTH);


        // AGREGAR PANELES A LA VENTANA PRINCIPAL
        // El panel izquierdo ocupará el oeste y el derecho el centro
        add(panelIzquierdo, BorderLayout.WEST);
        add(panelDerecho, BorderLayout.CENTER);


        // EVENTOS DE LOS BOTONES

        // Evento Guardar Guía
        btnGuardarGuia.addActionListener(e -> {
            String id = txtIdGuia.getText();
            String nombre = txtNombreGuia.getText();
            String idioma = txtIdioma.getText();

            if (id.isEmpty() || nombre.isEmpty() || idioma.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            gestor.agregarEntidad(new GuiaTuristico(id, nombre, idioma));
            JOptionPane.showMessageDialog(this, "Guía registrado exitosamente.");
            txtIdGuia.setText(""); txtNombreGuia.setText(""); txtIdioma.setText("");
        });

        // Evento Guardar Vehículo
        btnGuardarVehiculo.addActionListener(e -> {
            try {
                String id = txtIdVehiculo.getText();
                String modelo = txtNombreVehiculo.getText();
                String patente = txtPatente.getText();
                int capacidad = Integer.parseInt(txtCapacidad.getText());

                if (id.isEmpty() || modelo.isEmpty() || patente.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Complete todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                gestor.agregarEntidad(new Vehiculo(id, modelo, patente, capacidad));
                JOptionPane.showMessageDialog(this, "Vehículo registrado exitosamente.");
                txtIdVehiculo.setText(""); txtNombreVehiculo.setText(""); txtPatente.setText(""); txtCapacidad.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "La capacidad debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Evento Guardar Colaborador
        btnGuardarColab.addActionListener(e -> {
            String id = txtIdColab.getText();
            String nombre = txtNombreColab.getText();
            String empresa = txtEmpresa.getText();

            if (id.isEmpty() || nombre.isEmpty() || empresa.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            gestor.agregarEntidad(new ColaboradorExterno(id, nombre, empresa));
            JOptionPane.showMessageDialog(this, "Colaborador registrado exitosamente.");
            txtIdColab.setText(""); txtNombreColab.setText(""); txtEmpresa.setText("");
        });

        // Evento Mostrar Reporte
        btnActualizarReporte.addActionListener(e -> {
            areaReporte.setText(gestor.obtenerReporteCompleto());
        });
    }
}