import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Ejercicio3Preferencias extends JFrame implements ActionListener {
    private final JLabel etiquetaOpciones;
    private final JButton botonConfigurar;

    public Ejercicio3Preferencias() {
        setTitle("Ejercicio 3 - Panel de preferencias");
        setSize(430, 170);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        etiquetaOpciones = new JLabel("Opciones seleccionadas: Ninguna");
        botonConfigurar = new JButton("Configurar Preferencias");
        botonConfigurar.addActionListener(this);

        panel.add(etiquetaOpciones, BorderLayout.CENTER);
        panel.add(botonConfigurar, BorderLayout.SOUTH);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        PreferenciasDialog dialogo = new PreferenciasDialog(this, etiquetaOpciones);
        dialogo.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ejercicio3Preferencias().setVisible(true));
    }
}

class PreferenciasDialog extends JDialog implements ActionListener {
    private final JCheckBox checkModoOscuro;
    private final JCheckBox checkNotificaciones;
    private final JCheckBox checkAutoguardado;
    private final JLabel etiquetaPrincipal;

    public PreferenciasDialog(JFrame ventanaPadre, JLabel etiquetaPrincipal) {
        super(ventanaPadre, "Preferencias", true);
        this.etiquetaPrincipal = etiquetaPrincipal;

        setSize(300, 190);
        setLocationRelativeTo(ventanaPadre);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel panelOpciones = new JPanel(new GridLayout(3, 1));

        checkModoOscuro = new JCheckBox("Modo Oscuro");
        checkNotificaciones = new JCheckBox("Notificaciones");
        checkAutoguardado = new JCheckBox("Autoguardado");

        panelOpciones.add(checkModoOscuro);
        panelOpciones.add(checkNotificaciones);
        panelOpciones.add(checkAutoguardado);

        JButton botonAceptar = new JButton("Aceptar");
        botonAceptar.addActionListener(this);

        panel.add(panelOpciones, BorderLayout.CENTER);
        panel.add(botonAceptar, BorderLayout.SOUTH);
        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String opciones = "";

        if (checkModoOscuro.isSelected()) {
            opciones += "Modo Oscuro, ";
        }
        if (checkNotificaciones.isSelected()) {
            opciones += "Notificaciones, ";
        }
        if (checkAutoguardado.isSelected()) {
            opciones += "Autoguardado, ";
        }

        if (opciones.isEmpty()) {
            etiquetaPrincipal.setText("Opciones seleccionadas: Ninguna");
        } else {
            opciones = opciones.substring(0, opciones.length() - 2);
            etiquetaPrincipal.setText("Opciones seleccionadas: " + opciones);
        }

        dispose();
    }
}
