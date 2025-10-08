public class BmiService {

    public double calculate(int weightInKilograms, double heightInMeters) {
        double result;
        double h = Math.pow(heightInMeters, 2);
        result = weightInKilograms / h;
        int index = (int) result;
        return result;
    }
}
