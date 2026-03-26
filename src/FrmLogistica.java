import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Image;
import java.awt.Color;

public class FrmLogistica extends JFrame {
    private JTextField txtNumero, txtCliente, txtPeso, txtDistancia;
    private JComboBox<String> cbTipo;
    private JTable tablaEnvios;
    private DefaultTableModel modeloTabla;
    private Logistica gestion;

    public FrmLogistica() {
        gestion = new Logistica();
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("Administracion de Envios");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(240, 240, 240));
    }

    private void inicializarComponentes() {
        ImageIcon add = new ImageIcon("src/Imagenes/add.png");
        ImageIcon remove = new ImageIcon("src/Imagenes/remove.png");
        Image imgAdd = add.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        ImageIcon iconoAdd = new ImageIcon(imgAdd);
        Image imgRemove = remove.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        ImageIcon iconoRemove = new ImageIcon(imgRemove);

        // --- BOTONES SUPERIORES  ---
        JButton btnAgregar = new JButton("Añadir", iconoAdd);
        btnAgregar.setBounds(20, 10, 100, 80);
        btnAgregar.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnAgregar.setHorizontalTextPosition(SwingConstants.CENTER);
        add(btnAgregar);

        JButton btnEliminar = new JButton("Retirar", iconoRemove);
        btnEliminar.setBounds(130, 10, 100, 80);
        btnEliminar.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnEliminar.setHorizontalTextPosition(SwingConstants.CENTER);
        add(btnEliminar);

        // --- FORMULARIO  ---
        JLabel lblNum = new JLabel("Numero:");
        lblNum.setBounds(20, 100, 80, 25);
        add(lblNum);
        txtNumero = new JTextField();
        txtNumero.setBounds(110, 100, 150, 25);
        add(txtNumero);

        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(300, 100, 50, 25);
        add(lblTipo);
        cbTipo = new JComboBox<>(new String[]{"Terrestre", "Aereo", "Maritimo"});
        cbTipo.setBounds(360, 100, 150, 25);
        add(cbTipo);

        JLabel lblCliente = new JLabel("Cliente:");
        lblCliente.setBounds(20, 140, 80, 25);
        add(lblCliente);
        txtCliente = new JTextField();
        txtCliente.setBounds(110, 140, 150, 25);
        add(txtCliente);

        JLabel lblDist = new JLabel("Distancia Km:");
        lblDist.setBounds(300, 140, 100, 25);
        add(lblDist);
        txtDistancia = new JTextField();
        txtDistancia.setBounds(400, 140, 110, 25);
        add(txtDistancia);

        JLabel lblPeso = new JLabel("Peso Kg:");
        lblPeso.setBounds(20, 180, 80, 25);
        add(lblPeso);
        txtPeso = new JTextField();
        txtPeso.setBounds(110, 180, 150, 25);
        add(txtPeso);

        // --- BOTONES DE ACCION  ---
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(290, 180, 110, 30);
        btnGuardar.setBackground(new Color(40, 167, 69));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        add(btnGuardar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(410, 180, 110, 30);
        btnCancelar.setBackground(new Color(220, 53, 69));
        btnCancelar.setForeground(Color.WHITE);
        add(btnCancelar);

        // --- TABLA DE RESULTADOS ---
        String[] columnas = {"Tipo", "Codigo", "Cliente", "Peso", "Distancia", "Costo"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaEnvios = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tablaEnvios);
        scroll.setBounds(20, 230, 640, 250);
        add(scroll);

        // --- EVENTOS  ---
        btnGuardar.addActionListener(e -> accionGuardar());
        btnEliminar.addActionListener(e -> accionEliminar());
        btnCancelar.addActionListener(e -> limpiarCampos());
    }

    private void accionGuardar() {
    if (txtNumero.getText().trim().isEmpty() || txtCliente.getText().trim().isEmpty() || 
        txtPeso.getText().trim().isEmpty() || txtDistancia.getText().trim().isEmpty()) {
        
        JOptionPane.showMessageDialog(this, "Debe completar todos los datos antes de guardar.");
        return; 
    }

    try {
        String codigo = txtNumero.getText();
        String cliente = txtCliente.getText();
        double peso = Double.parseDouble(txtPeso.getText());
        double distancia = Double.parseDouble(txtDistancia.getText());
        String tipo = cbTipo.getSelectedItem().toString();

        Envio obj;

        if (tipo.equals("Terrestre")) {
            obj = new Terrestre(codigo, cliente, peso, distancia);
        } else if (tipo.equals("Aereo")) {
            obj = new Aereo(codigo, cliente, peso, distancia);
        } else {
            obj = new Maritimo(codigo, cliente, peso, distancia);
        }

        gestion.agregar(obj);
        actualizarTabla();
        limpiarCampos();
        JOptionPane.showMessageDialog(this, "Registro guardado con exito.");

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Error: Peso y Distancia deben ser numeros validos.");
    } 
}

    private void accionEliminar() {
        int fila = tablaEnvios.getSelectedRow();
        if (fila >= 0) {
            gestion.eliminar(fila);
            actualizarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione una fila para eliminar.");
        }
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Envio e : gestion.getLista()) {
            Object[] row = {
                e.getClass().getSimpleName(),
                e.getCodigo(),
                e.getCliente(),
                e.getPeso(),
                e.getDistancia(),
                String.format("%.1f", e.calcularTarifa())
            };
            modeloTabla.addRow(row);
        }
    }

    private void limpiarCampos() {
        txtNumero.setText("");
        txtCliente.setText("");
        txtPeso.setText("");
        txtDistancia.setText("");
    }
}