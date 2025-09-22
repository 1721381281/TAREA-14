//Componentes contenedores
public class AgendaPersonal extends JFrame {
    // Componentes
    private JTable table;
    private DefaultTableModel model;
    private JSpinner dateSpinner, timeSpinner;
    private JTextField descripcionField;
    private JButton btnAgregar, btnEliminar, btnSalir;

    public AgendaPersonal() {
        setTitle("Agenda Personal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(20,20));

        // Panel entrada
        JPanel entradaPanel = new JPanel(new GridLayout(6, 4, 9, 9));
        entradaPanel.setBorder(BorderFactory.createTitledBorder("Agregar Evento"));

        // Fecha
        SpinnerDateModel fechaModel = new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH);
        dateSpinner = new JSpinner(fechaModel);
        dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "dd/MM/yyyy"));
        entradaPanel.add(new JLabel("Fecha:"));
        entradaPanel.add(dateSpinner);

        // Hora
        SpinnerDateModel horaModel = new SpinnerDateModel(new Date(), null, null, Calendar.HOUR_OF_DAY);
        timeSpinner = new JSpinner(horaModel);
        timeSpinner.setEditor(new JSpinner.DateEditor(timeSpinner, "HH:mm"));
        entradaPanel.add(new JLabel("Hora:"));
        entradaPanel.add(timeSpinner);

        // Descripción
        descripcionField = new JTextField();
        entradaPanel.add(new JLabel("Descripción:"));
        entradaPanel.add(descripcionField);

        // Panel botones
        JPanel botonesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        btnAgregar = new JButton("Agregar");
        btnEliminar = new JButton("Eliminar seleccionado");
        btnSalir = new JButton("Salir");
        botonesPanel.add(btnAgregar);
        botonesPanel.add(btnEliminar);
        botonesPanel.add(btnSalir);

        // Tabla
        String[] columnas = {"Fecha", "Hora", "Descripción"};
        model = new DefaultTableModel(null, columnas);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        // Organizar en el frame
        add(entradaPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(botonesPanel, BorderLayout.SOUTH);

        // Acciones
        btnAgregar.addActionListener(e -> agregarEvento());
        btnEliminar.addActionListener(e -> eliminarEvento());
        btnSalir.addActionListener(e -> dispose());
    }

    private void agregarEvento() {
        String descripcion = descripcionField.getText().trim();
        if (descripcion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "La descripción no puede estar vacía", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Date fecha = (Date) dateSpinner.getValue();
        Date hora = (Date) timeSpinner.getValue();

        SimpleDateFormat dfFecha = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat dfHora = new SimpleDateFormat("HH:mm");

        String fechaStr = dfFecha.format(fecha);
        String horaStr = dfHora.format(hora);

        model.addRow(new Object[]{fechaStr, horaStr, descripcion});
        descripcionField.setText("");
        descripcionField.requestFocus();
    }

    private void eliminarEvento() {
        int fila = table.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un evento primero");
            return;
        }
        int resp = JOptionPane.showConfirmDialog(this, "¿Eliminar el evento seleccionado?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        if (resp == JOptionPane.YES_OPTION) {
            model.removeRow(fila);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AgendaPersonal().setVisible(true);
        });
    }
}
