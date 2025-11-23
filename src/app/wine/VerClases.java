package app.wine;

import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;

public class VerClases {
    public static void main(String[] args) throws Exception {
        
        DataSource source = new DataSource("wine.arff");
        Instances data = source.getDataSet();
        
        data.setClassIndex(data.numAttributes() - 1);
        
        System.out.println("Clases del dataset:");
        for (int i = 0; i < data.classAttribute().numValues(); i++) {
            System.out.println(i + " -> " + data.classAttribute().value(i));
        }
    }
}
