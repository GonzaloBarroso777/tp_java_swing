import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Ejercicio1Formulario extends JFrame implements ActionListener {
    private final JTextField campoNombre;
    private final JLabel etiquetaResultado;

    public Ejercicio1Formulario() {
        setTitle("Ejercicio 1 - Formulario interactivo");
        setSize(400, 160);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel panelEntrada = new JPanel(new FlowLayout());

        JLabel etiquetaNombre = new JLabel("Introduce tu nombre:");
        campoNombre = new JTextField(20);

        JButton botonSaludar = new JButton("Saludar");
        botonSaludar.addActionListener(this);

        etiquetaResultado = new JLabel(" ");

        panelEntrada.add(etiquetaNombre);
        panelEntrada.add(campoNombre);
        panelEntrada.add(botonSaludar);

        panel.add(panelEntrada, BorderLayout.CENTER);
        panel.add(etiquetaResultado, BorderLayout.SOUTH);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String nombre = campoNombre.getText();
        etiquetaResultado.setText("¡Hola, " + nombre + "!");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ejercicio1Formulario().setVisible(true));
    }
}
