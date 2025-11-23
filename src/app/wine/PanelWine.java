package app.wine;

import javax.swing.*;
import java.awt.*;

public class PanelWine extends JPanel {

    private JTextField txt1, txt2, txt3, txt4;
    private JButton btnPredecir;

    public PanelWine() {
        setLayout(new GridLayout(5, 2, 5, 5));

        add(new JLabel("Alcohol:"));
        txt1 = new JTextField();
        add(txt1);

        add(new JLabel("Malic Acid:"));
        txt2 = new JTextField();
        add(txt2);

        add(new JLabel("Ash:"));
        txt3 = new JTextField();
        add(txt3);

        add(new JLabel("Alcalinity of Ash:"));
        txt4 = new JTextField();
        add(txt4);

        btnPredecir = new JButton("Predecir");
        add(btnPredecir);
        
        btnPredecir.addActionListener(e -> {
            try {
                double v1 = Double.parseDouble(txt1.getText()); // Alcohol
                double v2 = Double.parseDouble(txt2.getText()); // Malic acid
                double v3 = Double.parseDouble(txt3.getText()); // Ash
                double v4 = Double.parseDouble(txt4.getText()); // Alcalinity of ash

                // ===========================================
                // CARGAR MODELO
                // ===========================================
                weka.classifiers.Classifier model = 
                    (weka.classifiers.Classifier) weka.core.SerializationHelper.read("Wine.model");

                // ===========================================
                // CREAR INSTANCIA CON 14 ATRIBUTOS
                // ===========================================
                weka.core.Instances data = new weka.core.Instances(
                    new java.io.BufferedReader(new java.io.FileReader("wine.arff")));

                data.setClassIndex(data.numAttributes() - 1);

                // Crear una instancia vacía
                weka.core.DenseInstance inst = new weka.core.DenseInstance(data.numAttributes());

                inst.setDataset(data);

                // Rellenar SOLO los 4 primeros atributos
                inst.setValue(0, v1); // Alcohol
                inst.setValue(1, v2); // Malic acid
                inst.setValue(2, v3); // Ash
                inst.setValue(3, v4); // Alcalinity_of_ash

                // Los demás atributos quedan en 0 automáticamente

                // ===========================================
                // PREDECIR
                // ===========================================
                double result = model.classifyInstance(inst);
                String clase = data.classAttribute().value((int) result);
                
                String etiqueta;

                switch (clase) {
                    case "class_1":
                        etiqueta = "Vino Tipo 1";
                        break;

                    case "class_2":
                        etiqueta = "Vino Tipo 2";
                        break;

                    case "class_3":
                        etiqueta = "Vino Tipo 3";
                        break;

                    default:
                        etiqueta = "Clase desconocida";
                        break;
                }


                JOptionPane.showMessageDialog(null, 
                    "Predicción del vino: " + etiqueta);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        });


    }
}
