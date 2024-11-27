package GUI;

import Control.ComidaControl;

import javax.swing.*;
import java.awt.*;

public class Comida extends JFrame {

    private ComidaControl comidaControl;

    public Comida() {
        setTitle("Comida");
        setSize(1080, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        comidaControl = new ComidaControl();
        JPanel panelVenta = Venta.crearPanelVenta();
        panelVenta.setPreferredSize(new Dimension(360, 720)); // Un tercio del ancho (360px) y la misma altura (720px)
        JPanel panelPrincipal = comidaControl.crearPanelPrincipal();
        panelPrincipal.setBackground(new Color(255, 204, 153));
        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setPreferredSize(new Dimension(720, 720)); // Tres tercios del ancho (720px) y la misma altura (720px)
        contenedor.add(panelPrincipal, BorderLayout.NORTH);
        contenedor.setBackground(new Color(255, 204, 153));
        setLayout(new BorderLayout());
        setJMenuBar(Menu.createMenuBar(this));
        this.add(contenedor, BorderLayout.CENTER);
        this.add(panelVenta, BorderLayout.EAST);
        setVisible(true);
    }
}
