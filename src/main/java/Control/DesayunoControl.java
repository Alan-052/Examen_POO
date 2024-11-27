package Control;

import GUI.Venta;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DesayunoControl {

    private JTextField[] camposDesayuno;
    private JButton[] botonesAgregar;
    private double[] preciosDesayunos = {20.0, 25.0, 50.0, 75.0, 100.0};
    private JPanel panelLista;
    private static final String ICO_AGREGAR = "/agregar.png";

    public JPanel crearPanelPrincipal() {
       
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(5, 3, 10, 10)); // 5 filas, 3 columnas, espaciado de 10px
        String[] nombresDesayuno = {"Tamales", "PanDulce", "Bolillo", "Telera", "Torta de Tamal"};
        camposDesayuno = new JTextField[5];
        botonesAgregar = new JButton[5];

        for (int i = 0; i < 5; i++) {
            camposDesayuno[i] = new JTextField(nombresDesayuno[i] + " - $" + preciosDesayunos[i]);
            camposDesayuno[i].setEditable(false);
            camposDesayuno[i].setForeground(Color.BLACK);
            camposDesayuno[i].setBackground(new Color(255, 255, 204));
            botonesAgregar[i] = new JButton("+");
            botonesAgregar[i].setIcon(getIcono(ICO_AGREGAR));
            botonesAgregar[i].setBackground(new Color(255, 255, 204));
            botonesAgregar[i].addActionListener(new AgregarProductoListener(nombresDesayuno[i], preciosDesayunos[i]));
            panelPrincipal.add(camposDesayuno[i]);
            panelPrincipal.add(new JLabel(""));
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
        JLabel etiqueta = new JLabel(producto);
        etiqueta.setForeground(Color.BLACK); 
        Venta.agregarProductoALaLista(producto); 
    }

    public JPanel getPanelLista() {
        return panelLista;
    }

    public DesayunoControl() {
        panelLista = new JPanel();
        panelLista.setLayout(new BoxLayout(panelLista, BoxLayout.Y_AXIS));
        panelLista.setBackground(new Color(255, 204, 153)); 
    }

    private Icon getIcono(String ruta) {
        java.net.URL imgURL = DesayunoControl.class.getResource(ruta);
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
