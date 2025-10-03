public class Converter {
    public static void main(String[] args) {
        double celsius = 25.0;
        double fahrenheit = celsius * 9.0 / 5.0 + 32.0;
        System.out.println(celsius + " °C = " + fahrenheit + " °F");

        double fahrenheit2 = 77.0;
        double celsius2 = (fahrenheit2 - 32.0) * 5.0 / 9.0;
        System.out.println(fahrenheit2 + " °F = " + celsius2 + " °C");
    }
}
