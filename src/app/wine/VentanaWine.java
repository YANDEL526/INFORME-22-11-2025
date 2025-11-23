package app.wine;

import javax.swing.*;

public class VentanaWine extends JFrame {

    public VentanaWine() {
        setTitle("Predicción de Vino");
        setSize(300, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new PanelWine());
    }

    public static void main(String[] args) {
        new VentanaWine().setVisible(true);
    }
}
