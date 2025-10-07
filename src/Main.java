public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();
        int weightinkilograms = 98;
        double heightinmeters = 1.87;
        double result = service.calculate(weightinkilograms, heightinmeters);
        int index = (int) result;
        System.out.println(index);

    }
}
