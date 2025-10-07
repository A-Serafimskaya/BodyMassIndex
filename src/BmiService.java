public class BmiService {

    public double calculate(int weightinkilograms, double heightinmeters) {
        double result;
        double h = Math.pow(heightinmeters, 2);
        result = weightinkilograms / h;
        int index = (int) result;
        return result;
    }
}
