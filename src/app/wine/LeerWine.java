package app.wine;

import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;

public class LeerWine {
    public static void main(String[] args) throws Exception {

        DataSource source = new DataSource("wine.arff");
        Instances data = source.getDataSet();

        System.out.println("Atributos del dataset:");
        for (int i = 0; i < data.numAttributes(); i++) {
            System.out.println(i + " -> " + data.attribute(i).name());
        }

        System.out.println("\nNúmero de instancias: " + data.numInstances());
        System.out.println("Número de atributos: " + data.numAttributes());
    }
}
