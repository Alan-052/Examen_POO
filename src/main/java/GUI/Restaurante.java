package GUI;

import javax.swing.*;
import java.awt.*;

public class Restaurante extends JFrame {

    public Restaurante() {
        //NOTA: HE REUTILIZADO CODIGO DE MI PROYECTO FINAL DE POO , ESPERO ESTO NO ESTE MAL
        setTitle("Restaurante Pancho");
        setSize(1080, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        // Fondo en color naranja claro
        getContentPane().setBackground(new Color(255, 204, 153));

        // Instancia del Menu
        setJMenuBar(Menu.createMenuBar(this));
        setLayout(new BorderLayout());
        
        // Panel que contiene los labels
        JPanel panelLabels = new JPanel();
        panelLabels.setLayout(new BoxLayout(panelLabels, BoxLayout.Y_AXIS));
        panelLabels.setBackground(new Color(255, 204, 153)); // Asegurar que el fondo coincide

        //textos
        JLabel bienvenidoLabel = new JLabel("Bienvenido al Restaurante Pancho", SwingConstants.CENTER);
        bienvenidoLabel.setFont(new Font("Verdana", Font.BOLD, 36));
        bienvenidoLabel.setForeground(Color.BLACK);

        JLabel saborMexicoLabel = new JLabel("Sabor a México", SwingConstants.CENTER);
        saborMexicoLabel.setFont(new Font("Verdana", Font.ITALIC, 24));
        saborMexicoLabel.setForeground(Color.BLACK);

        // Añadir labels al panel
        panelLabels.add(bienvenidoLabel);
        panelLabels.add(Box.createRigidArea(new Dimension(0, 20))); // Espacio entre labels
        panelLabels.add(saborMexicoLabel);

        this.add(panelLabels, BorderLayout.CENTER);
        //Fondo
        JLabel imagenLabel = new JLabel();
        imagenLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imagenLabel.setVerticalAlignment(SwingConstants.CENTER);
        ImageIcon icono = new ImageIcon(getClass().getResource("/fondo.png"));
        imagenLabel.setIcon(icono);
        this.add(imagenLabel, BorderLayout.SOUTH); 
        setVisible(true);
    }
}
