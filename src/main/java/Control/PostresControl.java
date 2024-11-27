package Control;

import GUI.Venta;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PostresControl {

    private JTextField[] camposPostres;
    private JButton[] botonesAgregar;
    private double[] preciosPostres = {25.0, 30.0, 35.0, 40.0, 45.0}; 
    private static final String ICO_AGREGAR = "/agregar.png"; 

    public JPanel crearPanelPrincipal() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(5, 2, 10, 10)); // 5 filas, 2 columnas, espaciado de 10px
        String[] nombresPostres = {"Flan", "Gelatina", "Pastel de Tres Leches", "Arroz con Leche", "Churros"};

        camposPostres = new JTextField[5];
        botonesAgregar = new JButton[5];

        for (int i = 0; i < 5; i++) {
            camposPostres[i] = new JTextField(nombresPostres[i] + " - $" + preciosPostres[i]);
            camposPostres[i].setEditable(false);
            camposPostres[i].setForeground(Color.BLACK);
            camposPostres[i].setBackground(new Color(255, 255, 204));
            botonesAgregar[i] = new JButton("+");
            botonesAgregar[i].setIcon(getIcono(ICO_AGREGAR));
            botonesAgregar[i].setBackground(new Color(255, 255, 204));
            botonesAgregar[i].addActionListener(new AgregarProductoListener(nombresPostres[i], preciosPostres[i]));
            panelPrincipal.add(camposPostres[i]);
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
        panel.add(new JLabel("")); // Espacio vacío
        panel.add(botonAgregar);

        ventanaCantidad.add(panel);
        ventanaCantidad.setVisible(true);
    }

    public void agregarProducto(String productoSeleccionado, double precio, int cantidad) {
        String producto = cantidad + " x " + productoSeleccionado + " - $" + (precio * cantidad);
        Venta.agregarProductoALaLista(producto);
    }

    public PostresControl() {
        // Constructor vacío si es necesario
    }

    private Icon getIcono(String ruta) {
        java.net.URL imgURL = PostresControl.class.getResource(ruta);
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
