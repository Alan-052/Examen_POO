package GUI;

import Control.BebidasControl;

import javax.swing.*;
import java.awt.*;

public class Bebidas extends JFrame {

    private BebidasControl bebidasControl;

    public Bebidas() {
        setTitle("Bebidas");
        setSize(1080, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        bebidasControl = new BebidasControl();

        // Inicialización del panel de venta 
        JPanel panelVenta = Venta.crearPanelVenta();
        panelVenta.setPreferredSize(new Dimension(360, 720)); // Un tercio del ancho (360px) y la misma altura (720px)

        // Panel de esta clase
        JPanel panelPrincipal = bebidasControl.crearPanelPrincipal();
        panelPrincipal.setBackground(new Color(255, 204, 153));

        //Contenedor de paneles
        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setPreferredSize(new Dimension(720, 720)); // Tres tercios del ancho (720px) y la misma altura (720px)
        contenedor.add(panelPrincipal, BorderLayout.NORTH);
        contenedor.setBackground(new Color(255, 204, 153));//sobraba este espacio xd. por eso lo pinte del mismo color 

        setLayout(new BorderLayout());
        setJMenuBar(Menu.createMenuBar(this));
        this.add(contenedor, BorderLayout.CENTER);
        this.add(panelVenta, BorderLayout.EAST);
        setVisible(true);
    }
}
