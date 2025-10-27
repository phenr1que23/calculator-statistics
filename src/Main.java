import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        while (mainMenu()) {}
    }

    private static boolean mainMenu(){
        System.out.println("Welcome to OUR CALCULATOR!!");
        System.out.println("Choose the option: ");
        System.out.println("1 - Mean Calculator");
        System.out.println("2 - Median Calculator");
        System.out.println("3 - Mode Calculator");
        System.out.println("4 - Exit Code");
        int choice;

        try{
            String inputChoice = sc.nextLine();
            choice = Integer.parseInt(inputChoice);
        }catch (NumberFormatException e){
            System.out.println("Insert a valid value.");
            return true;
        }

        if(choice == 1){
            System.out.println("Insert the values (separate with space): ");
            String values = sc.nextLine();
            String[] valuesList = values.split(" ");
            ArrayList<Double> doubleValues;
            try {
                doubleValues = toDouble(valuesList);
            }catch (NumberFormatException e){
                System.out.println("Insert a valid value.");
                return true;
            }

            System.out.printf("Mean: %.2f%n", Calculator.meanCalculator(doubleValues));
            System.out.printf("Populational Variance: %.2f%n", Calculator.populationalVarianceCalculator(Calculator.meanCalculator(doubleValues), doubleValues));
            System.out.printf("Sample Variance: %.2f%n", Calculator.sampleVarianceCalculator(Calculator.meanCalculator(doubleValues), doubleValues));
            System.out.printf("Standard Deviation: %.2f%n", Calculator.sampleStandardDeviationCalculator(Calculator.sampleVarianceCalculator(Calculator.meanCalculator(doubleValues), doubleValues)));
        }
        else if(choice == 2){
            System.out.println("Insert the values (separate with space): ");
            String values = sc.nextLine();
            String[] valuesList = values.split(" ");
            ArrayList<Double> doubleValues;
            try {
                doubleValues = toDouble(valuesList);
            }catch (NumberFormatException e){
                System.out.println("Insert a valid value.");
                return true;
            }
            System.out.printf("Median: %.2f%n", Calculator.medianCalculator(doubleValues));
        }
        else if(choice == 3){
            System.out.println("Insert the values (separate with space): ");
            String values = sc.nextLine();
            String[] valuesList = values.split(" ");
            ArrayList<Double> doubleValues;
            try {
                doubleValues = toDouble(valuesList);
            }catch (NumberFormatException e){
                System.out.println("Insert a valid value.");
                return true;
            }
            ArrayList<Double> result = Calculator.modeCalculator(doubleValues);
            if(result == null){
                System.out.println("Mode doesn't exist.");
            }
            else{
                System.out.println("Mode: " + result);
            }
        }
        else if(choice == 4){
            System.out.println("Exiting...");
            return false;
        }
        else {
            System.out.println("Invalid option.");
        }
        System.out.println("\nDo you want to exit? (y/n)");
        String exitChoice = sc.nextLine().trim().toLowerCase();

        return !exitChoice.equals("y");
    }

    private static ArrayList<Double> toDouble(String[] valuesList){
        ArrayList<Double> dblValuesList = new ArrayList<>();
        for(int i = 0; i < valuesList.length; i++){
            dblValuesList.add(Double.parseDouble(valuesList[i]));
        }
        return dblValuesList;
    }
}