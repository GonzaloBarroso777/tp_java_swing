import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Ejercicio4Login extends JFrame implements ActionListener {
    private final JTextField campoUsuario;
    private final JPasswordField campoContrasena;
    private final char[] contrasenaSecreta = {'1', '2', '3', '4'};

    public Ejercicio4Login() {
        setTitle("Ejercicio 4 - Login");
        setSize(350, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 8, 8));

        JLabel etiquetaUsuario = new JLabel("Usuario:");
        campoUsuario = new JTextField(20);

        JLabel etiquetaContrasena = new JLabel("Contraseña:");
        campoContrasena = new JPasswordField("", 20);
        campoContrasena.setEchoChar('*');

        JButton botonAcceder = new JButton("Acceder");
        botonAcceder.addActionListener(this);

        panel.add(etiquetaUsuario);
        panel.add(campoUsuario);
        panel.add(etiquetaContrasena);
        panel.add(campoContrasena);
        panel.add(new JLabel(""));
        panel.add(botonAcceder);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        char[] contrasenaIngresada = campoContrasena.getPassword();

        if (Arrays.equals(contrasenaIngresada, contrasenaSecreta)) {
            JOptionPane.showMessageDialog(this, "Acceso correcto");
        } else {
            JOptionPane.showMessageDialog(this, "Contraseña incorrecta");
        }

        Arrays.fill(contrasenaIngresada, '\0');
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ejercicio4Login().setVisible(true));
    }
}
