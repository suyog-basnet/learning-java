import java.util.Scanner;
public class Ch17TemperatureConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String choice;
        double temperature, convertedTemperature;

        System.out.print("Enter the temperature value to convert: ");
        temperature = scanner.nextDouble();

        System.out.print("Convert to Celsius or Fahrenheit? (C/F): ");
        choice = scanner.next().toUpperCase();

        convertedTemperature = choice.equals("C") ? (temperature - 32) * 5/9.0 : temperature * 9/5.0 + 32;

        System.out.printf("Converted temperature: %.1f°%s\n" ,convertedTemperature, choice);

        scanner.close();

    }
}
