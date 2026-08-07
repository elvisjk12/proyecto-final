/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package producto;

/**
 *
 * @author elvis
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class FormularioVentas extends JFrame {

    // Componentes del Cliente
    private JTextField txtRncCliente;
    private JTextField txtEmpresaCliente;

    // Componentes del Software
    private JComboBox<Object> cbSistemas;
    private JTextField txtNumLicencias;
    private JTextField txtPrecioLicencia;
    private JButton btnAgregarSoftware;
    private JButton btnEliminarSoftware;
    private JButton btnFinalizarVenta;

    // Tabla y Totales
    private JTable tablaDetalle;
    private DefaultTableModel modeloTabla;
    private JLabel lblTotal;
    private double totalPagar = 0.0;

    public FormularioVentas() {
        setTitle("Sistema de Ventas - Licenciamiento de Software");
        setSize(850, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ----------------------------------------------------
        // PANEL NORTE: Datos del Cliente y Selección de Software
        // ----------------------------------------------------
        JPanel panelNorte = new JPanel();
        panelNorte.setLayout(new BoxLayout(panelNorte, BoxLayout.Y_AXIS));

        // Datos del Cliente
        JPanel panelCliente = new JPanel(new GridLayout(1, 4, 10, 10));
        panelCliente.setBorder(BorderFactory.createTitledBorder("Datos del Cliente / Empresa"));

        txtRncCliente = new JTextField();
        txtEmpresaCliente = new JTextField();

        panelCliente.add(new JLabel("Identificación / RNC:"));
        panelCliente.add(txtRncCliente);
        panelCliente.add(new JLabel("Nombre / Razón Social:"));
        panelCliente.add(txtEmpresaCliente);

        // Selección de Software
        JPanel panelSoftware = new JPanel(new GridLayout(2, 4, 10, 10));
        panelSoftware.setBorder(BorderFactory.createTitledBorder("Selección de Software y Licencias"));

        cbSistemas = new JComboBox<>();
        txtNumLicencias = new JTextField();
        txtPrecioLicencia = new JTextField();
        txtPrecioLicencia.setEditable(false);
        btnAgregarSoftware = new JButton("Agregar Licencia");

        cargarSistemasDisponibles();

        panelSoftware.add(new JLabel("Sistema / Módulo:"));
        panelSoftware.add(cbSistemas);
        panelSoftware.add(new JLabel("Precio por Licencia ($):"));
        panelSoftware.add(txtPrecioLicencia);

        panelSoftware.add(new JLabel("N° de Licencias / Usuarios:"));
        panelSoftware.add(txtNumLicencias);
        panelSoftware.add(new JLabel(""));
        panelSoftware.add(btnAgregarSoftware);

        panelNorte.add(panelCliente);
        panelNorte.add(panelSoftware);

        add(panelNorte, BorderLayout.NORTH);

        // ----------------------------------------------------
        // PANEL CENTRAL: Tabla de Selección
        // ----------------------------------------------------
        String[] columnas = {"ID", "Sistema / Módulo", "Tipo Licencia", "Precio Unitario", "Licencias", "Subtotal"};

        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaDetalle = new JTable(modeloTabla);
        add(new JScrollPane(tablaDetalle), BorderLayout.CENTER);

        // ----------------------------------------------------
        // PANEL INFERIOR: Botones y Total
        // ----------------------------------------------------
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        btnEliminarSoftware = new JButton("Eliminar Seleccionado");
        lblTotal = new JLabel("Total Contratado: $0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 18));

        btnFinalizarVenta = new JButton("Procesar Venta / Licencia");
        btnFinalizarVenta.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel panelIzquierdo = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        panelIzquierdo.add(btnEliminarSoftware);
        panelIzquierdo.add(lblTotal);

        panelInferior.add(panelIzquierdo, BorderLayout.WEST);
        panelInferior.add(btnFinalizarVenta, BorderLayout.EAST);

        add(panelInferior, BorderLayout.SOUTH);

        // Eventos
        configurarEventos();
    }

    private void cargarSistemasDisponibles() {
        cbSistemas.addItem("-- Seleccionar Sistema --");
        cbSistemas.addItem(new SistemaSoftware(201, "Sistema ERP Contable", 1200.00, "Anual"));
        cbSistemas.addItem(new SistemaSoftware(202, "Módulo Punto de Venta (POS)", 450.00, "Licencia Vitalicia"));
        cbSistemas.addItem(new SistemaSoftware(203, "Sistema CRM Comercial", 25.00, "Mensual por Usuario"));
        cbSistemas.addItem(new SistemaSoftware(204, "Módulo Facturación Electrónica", 300.00, "Anual"));
    }

    private void configurarEventos() {
        cbSistemas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Object seleccionado = cbSistemas.getSelectedItem();
                if (seleccionado instanceof SistemaSoftware) {
                    SistemaSoftware sis = (SistemaSoftware) seleccionado;
                    txtPrecioLicencia.setText(String.format("%.2f", sis.getPrecioLicencia()));
                } else {
                    txtPrecioLicencia.setText("");
                }
            }
        });

        btnAgregarSoftware.addActionListener(e -> agregarFila());
        btnEliminarSoftware.addActionListener(e -> eliminarFila());
        btnFinalizarVenta.addActionListener(e -> registrarVenta());
    }

    private void agregarFila() {
        // 1. Validar que la selección no sea la opción por defecto ("-- Seleccionar Sistema --")
        if (!(cbSistemas.getSelectedItem() instanceof SistemaSoftware)) {
            JOptionPane.showMessageDialog(this, "Selecciona un sistema o módulo válido.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2. Validar cantidad de licencias
        int licencias;
        try {
            licencias = Integer.parseInt(txtNumLicencias.getText().trim());
            if (licencias <= 0) {
                JOptionPane.showMessageDialog(this, "El número de licencias debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingresa un número entero válido en el campo de licencias.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3. Obtener el objeto y realizar la multiplicación
        SistemaSoftware sis = (SistemaSoftware) cbSistemas.getSelectedItem();
        double subtotal = licencias * sis.getPrecioLicencia();

        Object[] fila = {
            sis.getId(),
            sis.getNombreModulo(),
            sis.getTipoLicencia(),
            String.format("%.2f", sis.getPrecioLicencia()),
            licencias,
            String.format("%.2f", subtotal)
        };
        modeloTabla.addRow(fila);

        totalPagar += subtotal;
        lblTotal.setText(String.format("Total Contratado: $%.2f", totalPagar));

        txtNumLicencias.setText("");
        cbSistemas.setSelectedIndex(0);
        txtPrecioLicencia.setText("");
    }

    private void eliminarFila() {
        int filaSeleccionada = tablaDetalle.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una fila de la tabla para eliminar.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double subtotalFila = Double.parseDouble(modeloTabla.getValueAt(filaSeleccionada, 5).toString().replace(",", "."));
        totalPagar -= subtotalFila;

        modeloTabla.removeRow(filaSeleccionada);
        lblTotal.setText(String.format("Total Contratado: $%.2f", totalPagar));
    }

    private void registrarVenta() {
        String rnc = txtRncCliente.getText().trim();
        String empresa = txtEmpresaCliente.getText().trim();

        if (rnc.isEmpty() || empresa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, completa la Identificación/RNC y Nombre del cliente.", "Datos Faltantes", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (modeloTabla.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No has agregado ningún paquete de software a la orden.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<DetalleVenta> listaDetalles = new ArrayList<>();

        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            int idSoftware = Integer.parseInt(modeloTabla.getValueAt(i, 0).toString());
            double precioUnitario = Double.parseDouble(modeloTabla.getValueAt(i, 3).toString().replace(",", "."));
            int cantLicencias = Integer.parseInt(modeloTabla.getValueAt(i, 4).toString());
            double subtotal = Double.parseDouble(modeloTabla.getValueAt(i, 5).toString().replace(",", "."));

            listaDetalles.add(new DetalleVenta(idSoftware, cantLicencias, precioUnitario, subtotal));
        }

        // Instancia la clase principal alojada en Productos.java
        Productos nuevaVenta = new Productos(rnc, empresa, totalPagar, listaDetalles);

        JOptionPane.showMessageDialog(this, "Venta registrada con éxito.\nCliente: " + empresa + "\nTotal: $" + String.format("%.2f", totalPagar), "Éxito", JOptionPane.INFORMATION_MESSAGE);

        modeloTabla.setRowCount(0);
        totalPagar = 0.0;
        lblTotal.setText("Total Contratado: $0.00");
        txtRncCliente.setText("");
        txtEmpresaCliente.setText("");
    }

    // Método principal para ejecutar el programa
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormularioVentas().setVisible(true));
    }
}
