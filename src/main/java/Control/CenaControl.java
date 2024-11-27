package Control;

import GUI.Venta;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CenaControl {

    private JTextField[] camposCena;
    private JButton[] botonesAgregar;
    private double[] preciosCena = {50.0, 60.0, 70.0, 80.0, 90.0}; 
    private static final String ICO_AGREGAR = "/agregar.png";

    public JPanel crearPanelPrincipal() {

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(5, 2, 10, 10)); // 5 filas, 2 columnas, espaciado de 10px

        String[] nombresCena = {"Sopa de Tortilla", "Mole Poblano", "Tostadas", "Pozole", "Chiles Rellenos"};
        camposCena = new JTextField[5];
        botonesAgregar = new JButton[5];

        for (int i = 0; i < 5; i++) {
            camposCena[i] = new JTextField(nombresCena[i] + " - $" + preciosCena[i]);
            camposCena[i].setEditable(false);
            camposCena[i].setForeground(Color.BLACK);
            camposCena[i].setBackground(new Color(255, 255, 204));
            botonesAgregar[i] = new JButton("+");
            botonesAgregar[i].setIcon(getIcono(ICO_AGREGAR)); 
            botonesAgregar[i].setBackground(new Color(255, 255, 204)); 
            botonesAgregar[i].addActionListener(new AgregarProductoListener(nombresCena[i], preciosCena[i]));
            panelPrincipal.add(camposCena[i]);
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
        panel.add(new JLabel(""));
        panel.add(botonAgregar);

        ventanaCantidad.add(panel);
        ventanaCantidad.setVisible(true);
    }

    public void agregarProducto(String productoSeleccionado, double precio, int cantidad) {
        String producto = cantidad + " x " + productoSeleccionado + " - $" + (precio * cantidad);
        Venta.agregarProductoALaLista(producto);
    }

    public CenaControl() {
        //
    }

    private Icon getIcono(String ruta) {
        java.net.URL imgURL = CenaControl.class.getResource(ruta);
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
