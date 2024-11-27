package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Menu {
    //Rutas de los iconos
    private static final String ICO_HOME = "/casa.png";
    private static final String ICO_DESAYUNO = "/Desayuno.png";
    private static final String ICO_COMIDA = "/Comida.png";
    private static final String ICO_CENA = "/cena.png";
    private static final String ICO_BEBIDAS = "/bebidas.png";
    private static final String ICO_POSTRES = "/postre.png";
    private static final String ICO_SALIR = "/out.png";

    public static JMenuBar createMenuBar(JFrame currentFrame) {
        JMenuBar menubar = new JMenuBar();

        //menús con iconos
        JMenu homeMenu = new JMenu("Home");
        homeMenu.setIcon(getIcono(ICO_HOME));
        JMenu desayunoMenu = new JMenu("Desayuno");
        desayunoMenu.setIcon(getIcono(ICO_DESAYUNO));
        JMenu comidaMenu = new JMenu("Comida");
        comidaMenu.setIcon(getIcono(ICO_COMIDA));
        JMenu cenaMenu = new JMenu("Cena");
        cenaMenu.setIcon(getIcono(ICO_CENA));
        JMenu bebidasMenu = new JMenu("Bebidas");
        bebidasMenu.setIcon(getIcono(ICO_BEBIDAS));
        JMenu postresMenu = new JMenu("Postres");
        postresMenu.setIcon(getIcono(ICO_POSTRES));
        JMenu salirMenu = new JMenu("Salir");
        salirMenu.setIcon(getIcono(ICO_SALIR));

        // Acciones de los menús
        JMenuItem homeItem = new JMenuItem("Home");
        homeItem.setIcon(getIcono(ICO_HOME));
        homeItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame homeFrame = new Restaurante();
                homeFrame.setVisible(true);
                currentFrame.dispose();
            }
        });
        homeMenu.add(homeItem);

        JMenuItem desayunoItem = new JMenuItem("Desayuno");
        desayunoItem.setIcon(getIcono(ICO_DESAYUNO));
        desayunoItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame desayunoFrame = new Desayuno();
                desayunoFrame.setVisible(true);
                currentFrame.dispose();
            }
        });
        desayunoMenu.add(desayunoItem);

        JMenuItem comidaItem = new JMenuItem("Comida");
        comidaItem.setIcon(getIcono(ICO_COMIDA));
        comidaItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame comidaFrame = new Comida();
                comidaFrame.setVisible(true);
                currentFrame.dispose();
            }
        });
        comidaMenu.add(comidaItem);

        JMenuItem cenaItem = new JMenuItem("Cena");
        cenaItem.setIcon(getIcono(ICO_CENA));
        cenaItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame cenaFrame = new Cena();
                cenaFrame.setVisible(true);
                currentFrame.dispose();
            }
        });
        cenaMenu.add(cenaItem);

        JMenuItem bebidasItem = new JMenuItem("Bebidas");
        bebidasItem.setIcon(getIcono(ICO_BEBIDAS));
        bebidasItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame bebidasFrame = new Bebidas();
                bebidasFrame.setVisible(true);
                currentFrame.dispose();
            }
        });
        bebidasMenu.add(bebidasItem);

        JMenuItem postresItem = new JMenuItem("Postres");
        postresItem.setIcon(getIcono(ICO_POSTRES));
        postresItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame postresFrame = new Postres();
                postresFrame.setVisible(true);
                currentFrame.dispose();
            }
        });
        postresMenu.add(postresItem);

        JMenuItem salirItem = new JMenuItem("Salir");
        salirItem.setIcon(getIcono(ICO_SALIR));
        salirItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int confirm = JOptionPane.showConfirmDialog(
                        currentFrame,
                        "¿Estás seguro de que deseas salir?",
                        "Confirmación de salida",
                        JOptionPane.YES_NO_OPTION
                );
                if (confirm == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
        salirMenu.add(salirItem);

        menubar.add(homeMenu);
        menubar.add(desayunoMenu);
        menubar.add(comidaMenu);
        menubar.add(cenaMenu);
        menubar.add(bebidasMenu);
        menubar.add(postresMenu);
        menubar.add(salirMenu);

        return menubar;
    }

    private static Icon getIcono(String ruta) {
        java.net.URL imgURL = Menu.class.getResource(ruta);
        if (imgURL != null) {
            return new ImageIcon(
                    new ImageIcon(imgURL).getImage().getScaledInstance(30, 30, java.awt.Image.SCALE_SMOOTH)
            );
        } else {
            System.err.println("No se encontró el recurso: " + ruta);//Para que el programa no explote si no encuentra los iconos xD
            return null;
        }
    }
}
