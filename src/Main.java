public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();
        int weightInKilograms = 98;
        double heightInMeters = 1.87;
        double result = service.calculate(weightInKilograms, heightInMeters);
        int index = (int) result;
        System.out.println(index);

    }
}
