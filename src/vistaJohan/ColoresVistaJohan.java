
package vistaJohan;
/**
 *
 * @author JohanCaro
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColoresVistaJohan extends JFrame {
    private JCheckBox chkVerde, chkAzul, chkRojo;
    private JButton btnAceptar;
    private JTextArea txtResultado;

    public ColoresVistaJohan() {

        setTitle("Colores con Lógica");
        setSize(350, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        chkVerde = new JCheckBox("Verde");
        chkAzul = new JCheckBox("Azul");
        chkRojo = new JCheckBox("Rojo");

        btnAceptar = new JButton("Aceptar");
        txtResultado = new JTextArea(6, 20);
        txtResultado.setEditable(false);

        add(chkVerde);
        add(chkAzul);
        add(chkRojo);
        add(btnAceptar);
        add(new JScrollPane(txtResultado));

        btnAceptar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String resultado = "Has seleccionado:\n";

                if (chkVerde.isSelected()) resultado += "- Verde\n";
                if (chkAzul.isSelected()) resultado += "- Azul\n";
                if (chkRojo.isSelected()) resultado += "- Rojo\n";

                if (!chkVerde.isSelected() && !chkAzul.isSelected() && !chkRojo.isSelected()) {
                    resultado = "No seleccionaste ningún color.";
                }

                txtResultado.setText(resultado);
            }
        });
    }

    public static void main(String[] args) {
        // Crear y mostrar la interfaz
        ColoresVistaJohan ventana = new ColoresVistaJohan();
        ventana.setVisible(true);
    }
}

