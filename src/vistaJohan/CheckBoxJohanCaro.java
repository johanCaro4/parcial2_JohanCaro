package vistaJohan;
/**
 *
 * @author JohanCaro
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;


public class CheckBoxJohanCaro extends JFrame {

    private JCheckBox chkMostrar;
    private JButton btnMostrar;
    private JTextArea txtSalida;

    public CheckBoxJohanCaro() {
        // Configuración básica de la ventana
        setTitle("Mostrar Nombre y Fecha");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la ventana
        setLayout(new BorderLayout(10, 10));

        // ----- Panel superior con el checkbox -----
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBorder(BorderFactory.createTitledBorder("Seleccione la opción"));
        chkMostrar = new JCheckBox("Mostrar información");
        panelSuperior.add(chkMostrar);

        // ----- Panel central con el área de texto -----
        txtSalida = new JTextArea(4, 25);
        txtSalida.setEditable(false);
        txtSalida.setBorder(BorderFactory.createTitledBorder("Resultado:"));
        JScrollPane scroll = new JScrollPane(txtSalida);

        // ----- Panel inferior con el botón -----
        JPanel panelInferior = new JPanel();
        btnMostrar = new JButton("Aceptar");
        panelInferior.add(btnMostrar);

        // Agregar los paneles al frame principal
        add(panelSuperior, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);

        // ----- Acción del botón -----
        btnMostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Si la casilla está seleccionada, muestra la información
                if (chkMostrar.isSelected()) {
                    String nombre = "Johan Sebastian Caro"; // Nombre a mostrar
                    String fecha = LocalDate.now().toString(); // Fecha actual
                    txtSalida.setText("Nombre: " + nombre + "\nFecha: " + fecha);
                } else {
                    // Mensaje si no se selecciona la casilla
                    txtSalida.setText("Por favor, selecciona la casilla para mostrar la información.");
                }
            }
        });
    }
        public static void main(String[] args) {
        // Crear y mostrar la ventana
        SwingUtilities.invokeLater(() -> {
            CheckBoxJohanCaro ventana = new CheckBoxJohanCaro();
            ventana.setVisible(true);
        });
    }
}