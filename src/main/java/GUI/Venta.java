package GUI;

import Control.PDFControl;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Venta {

    private static final String ICO_CONFIRMAR = "/confirmar.png";
    private static final String ICO_CANCELAR = "/cancelar.png";
    private static JPanel panelLista;
    private static List<String> productos = new ArrayList<>();
    private static double total = 0;

    public static JPanel crearPanelVenta() {
        JPanel panelVenta = new JPanel();
        panelVenta.setLayout(new BorderLayout());
        panelVenta.setBackground(new Color(204, 102, 0)); // Color naranja oscuro

        // Texto en el panel
        JLabel etiqueta = new JLabel("Restaurante Pancho");
        etiqueta.setHorizontalAlignment(SwingConstants.CENTER);
        etiqueta.setFont(new Font("Verdana", Font.BOLD, 24));
        etiqueta.setForeground(Color.WHITE); // Texto en color blanco
        panelVenta.add(etiqueta, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(new Color(204, 102, 0));

        // Botón Cancelar Compra y Salir
        JButton botonCancelar = new JButton("Cancelar y Salir");
        botonCancelar.setBackground(new java.awt.Color(255, 204, 204));
        botonCancelar.setIcon(getIcono(ICO_CANCELAR));
        botonCancelar.addActionListener(e -> System.exit(0));//cierra el programa
      
        
        // Botón Confirmar Compra con icono
        JButton botonConfirmar = new JButton("Confirmar Compra");
        botonConfirmar.setBackground(new java.awt.Color(130, 224, 170 ));
        botonConfirmar.setIcon(getIcono(ICO_CONFIRMAR));
        botonConfirmar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generarNotaVenta(); //LLamaal metodo para generar el pdf
                JOptionPane.showMessageDialog(panelVenta, "Compra Confirmada y PDF Generado");
            }
        });

        panelBotones.add(botonCancelar);
        panelBotones.add(botonConfirmar);

        panelVenta.add(panelBotones, BorderLayout.SOUTH);

        panelLista = new JPanel();
        panelLista.setLayout(new BoxLayout(panelLista, BoxLayout.Y_AXIS));
        panelLista.setBackground(new Color(204, 102, 0));
        JScrollPane scrollPane = new JScrollPane(panelLista);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        panelVenta.add(scrollPane, BorderLayout.CENTER);
        
        for (String producto : productos) {
            JLabel etiquetaProducto = new JLabel(producto);
            etiquetaProducto.setForeground(Color.WHITE);
            panelLista.add(etiquetaProducto);
        }

        return panelVenta;
    }

    public static void agregarProductoALaLista(String producto) {
        JLabel etiqueta = new JLabel(producto);
        etiqueta.setForeground(Color.WHITE);
        panelLista.add(etiqueta);
        panelLista.revalidate();
        panelLista.repaint();

        // Añade el producto a la lista y actualiza el total
        productos.add(producto);
        String[] partes = producto.split(" - \\$");
        total += Double.parseDouble(partes[1]);
    }

    private static void generarNotaVenta() {
        PDFControl pdfControl = new PDFControl();
        pdfControl.generarPDF(productos, total, "src/main/java/NotaV", LocalDateTime.now());
    }

    private static Icon getIcono(String ruta) {
        java.net.URL imgURL = Venta.class.getResource(ruta);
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
