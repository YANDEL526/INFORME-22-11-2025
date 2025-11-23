package app.wine;

import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;
import weka.classifiers.trees.J48;
import weka.classifiers.Classifier;
import weka.core.SerializationHelper;

public class EntrenarWine {
    public static void main(String[] args) throws Exception {

        // Cargar el dataset
        DataSource source = new DataSource("wine.arff");
        Instances data = source.getDataSet();

        // Establecer el índice de la clase (último atributo)
        data.setClassIndex(data.numAttributes() - 1);

        // Crear el clasificador J48
        J48 tree = new J48();

        // Entrenar el modelo
        tree.buildClassifier(data);

        // Guardar el modelo entrenado
        SerializationHelper.write("Wine.model", tree);

        System.out.println("Modelo entrenado y guardado como Wine.model");
    }
}
