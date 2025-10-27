import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Calculator {

    public static double meanCalculator(ArrayList<Double> dblValues){
        double sumValues = 0;
        for(int i = 0; i < dblValues.size(); i++){
            sumValues += dblValues.get(i);
        }
        return sumValues / dblValues.size();
    }

    public static double medianCalculator(ArrayList<Double> dblValues){
        Collections.sort(dblValues);
        if(dblValues.size()%2 != 0){
            return dblValues.get((dblValues.size() - 1) / 2);
        }
        else{
            return (dblValues.get((dblValues.size() - 1) / 2) + dblValues.get(dblValues.size() / 2)) / 2.0;
        }
    }

    public static ArrayList<Double> modeCalculator(ArrayList<Double> dblValues){
        ArrayList<Integer> valuesFrequency = new ArrayList<>();
        ArrayList<Double> results = new ArrayList<>();
        List<Double> distinctValues = dblValues.stream().distinct().toList();

        for(int i = 0; i < distinctValues.size(); i++){
            int frequency = 0;
            for(int j = 0; j < dblValues.size(); j++){
                if(dblValues.get(j).equals(distinctValues.get(i))){
                    frequency++;
                }
            }
            valuesFrequency.add(frequency);
        }
        int largerFrequency = 0;
        for(int i = 0; i < valuesFrequency.size(); i++){
                if(valuesFrequency.get(i) > largerFrequency){
                    largerFrequency = valuesFrequency.get(i);
                }
        }
        if(largerFrequency == 1){
            return null;
        }
        for(int i = 0; i < distinctValues.size(); i++){
            if(largerFrequency == valuesFrequency.get(i)){
                results.add(distinctValues.get(i));
            }
        }
        return results;
    }

    public static double populationalVarianceCalculator(double mean, ArrayList<Double> dblValues){
        double sumValues = 0;
        for(int i = 0; i < dblValues.size(); i++) {
            double diff = dblValues.get(i) - mean;
            sumValues += diff * diff;
        }
        return sumValues / dblValues.size();
    }
    public static double sampleVarianceCalculator(double mean, ArrayList<Double> dblValues){
        double sumValues = 0;
        for(int i = 0; i < dblValues.size(); i++) {
            double diff = dblValues.get(i) - mean;
            sumValues += diff * diff;
        }
        return sumValues / (dblValues.size() - 1);
    }

    public static double sampleStandardDeviationCalculator(double sampleVariance){
        return Math.sqrt(sampleVariance);
    }
}
