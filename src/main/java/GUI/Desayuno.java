package GUI;

import Control.DesayunoControl;

import javax.swing.*;
import java.awt.*;

public class Desayuno extends JFrame {

    private DesayunoControl desayunoControl;

    public Desayuno() {
        setTitle("Desayuno");
        setSize(1080, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        desayunoControl = new DesayunoControl();
        JPanel panelVenta = Venta.crearPanelVenta();
        panelVenta.setPreferredSize(new Dimension(360, 720)); // Un tercio del ancho (360px) y la misma altura (720px)
        JPanel panelPrincipal = desayunoControl.crearPanelPrincipal();
        panelPrincipal.setBackground(new Color(255, 204, 153)); // Mismo color que el Restaurante
        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setPreferredSize(new Dimension(720, 720)); // Tres tercios del ancho (720px) y la misma altura (720px)
        contenedor.add(panelPrincipal, BorderLayout.NORTH);
        contenedor.add(new JScrollPane(desayunoControl.getPanelLista()), BorderLayout.CENTER);
        contenedor.setBackground(new Color(255, 204, 153));
        setLayout(new BorderLayout());
        setJMenuBar(Menu.createMenuBar(this));
        this.add(contenedor, BorderLayout.CENTER);
        this.add(panelVenta, BorderLayout.EAST);
        setVisible(true);
    }
}
