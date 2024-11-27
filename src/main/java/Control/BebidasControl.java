package Control;

import GUI.Venta;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BebidasControl {

    private JTextField[] camposBebidas;
    private JButton[] botonesAgregar;
    private double[] preciosBebidas = {10.0, 15.0, 20.0, 25.0, 30.0};
    private static final String ICO_AGREGAR = "/agregar.png";

    public JPanel crearPanelPrincipal() {
        //panel principal
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(5, 2, 10, 10)); // 5 filas, 2 columnas, espaciado de 10px

        String[] nombresBebidas = {"Agua", "Refresco", "Jugo", "Café", "Té"};

        camposBebidas = new JTextField[5];
        botonesAgregar = new JButton[5];

        for (int i = 0; i < 5; i++) {
            camposBebidas[i] = new JTextField(nombresBebidas[i] + " - $" + preciosBebidas[i]);
            camposBebidas[i].setEditable(false);
            camposBebidas[i].setForeground(Color.BLACK);
            camposBebidas[i].setBackground(new Color(255, 255, 204)); // Color de fondo amarillo claro
            botonesAgregar[i] = new JButton("+");
            botonesAgregar[i].setIcon(getIcono(ICO_AGREGAR));
            botonesAgregar[i].setBackground(new Color(255, 255, 204)); // Color de fondo amarillo claro
            botonesAgregar[i].addActionListener(new AgregarProductoListener(nombresBebidas[i], preciosBebidas[i]));
            panelPrincipal.add(camposBebidas[i]);
            panelPrincipal.add(botonesAgregar[i]);
        }

        return panelPrincipal;
    }

    private class AgregarProductoListener implements ActionListener {
        private String producto;
        private double precio;

        public AgregarProductoListener(String producto, double precio) {
            this.producto = producto;
            this.precio = precio;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            abrirVentanaCantidad(producto, precio);
        }
    }

    private void abrirVentanaCantidad(String producto, double precio) {
        JFrame ventanaCantidad = new JFrame("Cantidad de " + producto);
        ventanaCantidad.setSize(300, 150);
        ventanaCantidad.setLocationRelativeTo(null);
        ventanaCantidad.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 2, 10, 10));

        JLabel etiquetaCantidad = new JLabel("Cantidad:");
        JTextField campoCantidad = new JTextField();
        JButton botonAgregar = new JButton("Agregar");

        botonAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int cantidad = Integer.parseInt(campoCantidad.getText());
                    if (cantidad > 0) {
                        agregarProducto(producto, precio, cantidad);
                        ventanaCantidad.dispose();
                    } else {
                        JOptionPane.showMessageDialog(ventanaCantidad, "Por favor ingresa una cantidad válida.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(ventanaCantidad, "Por favor ingresa un número válido.");
                }
            }
        });

        panel.add(etiquetaCantidad);
        panel.add(campoCantidad);
        panel.add(new JLabel("")); // vacio pa llenar gridlayout
        panel.add(botonAgregar);

        ventanaCantidad.add(panel);
        ventanaCantidad.setVisible(true);
    }

    public void agregarProducto(String productoSeleccionado, double precio, int cantidad) {
        String producto = cantidad + " x " + productoSeleccionado + " - $" + (precio * cantidad);
        Venta.agregarProductoALaLista(producto); // Añade el producto al panel de venta
    }

    public BebidasControl() {
        // 
    }

    private Icon getIcono(String ruta) {
        java.net.URL imgURL = BebidasControl.class.getResource(ruta);
        if (imgURL != null) {
            return new ImageIcon(
                    new ImageIcon(imgURL).getImage().getScaledInstance(20, 20, java.awt.Image.SCALE_SMOOTH)
            );
        } else {
            System.err.println("No se encontró el recurso: " + ruta);
            return null;
        }
    }
}
