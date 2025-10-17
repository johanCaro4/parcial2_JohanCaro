
package vistaJohan;
/**
 *
 * @author JohanCaro
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginVistaJohan extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnIniciar;
    private JButton btnCancelar;

    private static final String USUARIO_CORRECTO = "admin";
    private static final String PASSWORD_CORRECTO = "12345";

    public LoginVistaJohan() {
        setTitle("Login Sencillo");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("Usuario:"), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtUsuario = new JTextField(10);
        panel.add(txtUsuario, gbc);

        
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("Contraseña:"), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtPassword = new JPasswordField(10);
        panel.add(txtPassword, gbc);

        
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnIniciar = new JButton("Iniciar sesión");
        btnCancelar = new JButton("Cancelar");

        panelBotones.add(btnIniciar);
        panelBotones.add(btnCancelar);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(panelBotones, gbc);

        setContentPane(panel);

       
        btnIniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                validarUsuario();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarCampos();
            }
        });

        txtPassword.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    validarUsuario();
                }
            }
        });
    }

    private void validarUsuario() {
        String usuario = txtUsuario.getText();
        String password = new String(txtPassword.getPassword());

        if (usuario.equals(USUARIO_CORRECTO) && password.equals(PASSWORD_CORRECTO)) {
            JOptionPane.showMessageDialog(this, "Bienvenido " + usuario + "!", 
                    "Inicio de sesión exitoso", JOptionPane.INFORMATION_MESSAGE);
            dispose(); 
            mostrarVentanaPrincipal();
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos", 
                    "Error de autenticación", JOptionPane.ERROR_MESSAGE);
            limpiarCampos();
        }
    }

    private void limpiarCampos() {
        txtUsuario.setText("");
        txtPassword.setText("");
        txtUsuario.requestFocus();
    }

    private void mostrarVentanaPrincipal() {
        JFrame ventanaPrincipal = new JFrame("Aplicación Principal");
        ventanaPrincipal.setSize(600, 400);
        ventanaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaPrincipal.setLocationRelativeTo(null);

        JLabel label = new JLabel("¡Inicio de sesión exitoso! Bienvenido a la aplicación.", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        ventanaPrincipal.add(label);

        ventanaPrincipal.setVisible(true);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new LoginVistaJohan().setVisible(true);
            }
        });
    }
}