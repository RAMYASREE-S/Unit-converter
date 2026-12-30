import java.util.Scanner;

public class UnitConverter {

    private UnitValidator validator = new UnitValidator();
    private ConversionHistory history = new ConversionHistory();

    private static final double FAHRENHEIT_SCALE = 9.0 / 5.0;
    private static final double FAHRENHEIT_OFFSET = 32.0;
    private static final double KELVIN_OFFSET = 273.15;

    public double convert(double value, String from, String to)
            throws InvalidUnitException {

        String first = validator.getCategory(from);
        String second = validator.getCategory(to);

        if (!first.equals(second))
            throw new InvalidUnitException("Incompatible units!");

        if (first.equals("temperature"))
            return convertTemperature(value, from, to);

        return value * validator.getFactor(from)
                    / validator.getFactor(to);
    }

    public double convert(Conversion conversion)
            throws InvalidUnitException {

        return convert(conversion.getValue(),
                conversion.getFromUnit(),
                conversion.getToUnit());
    }

    private double convertTemperature(double value, String from, String to) {

        double celsius;

        if (from.equals("c"))
            celsius = value;
        else if (from.equals("f"))
            celsius = (value - FAHRENHEIT_OFFSET) / FAHRENHEIT_SCALE;
        else
            celsius = value - KELVIN_OFFSET;

        if (to.equals("c"))
            return celsius;
        else if (to.equals("f"))
            return celsius * FAHRENHEIT_SCALE + FAHRENHEIT_OFFSET;
        else
            return celsius + KELVIN_OFFSET;
    }

    public void start() {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Enter value: ");
                double value = sc.nextDouble();

                System.out.print("From unit (or exit): ");
                String from = sc.next();

                if (from.equals("exit"))
                    break;

                System.out.print("To unit: ");
                String to = sc.next();

                Conversion c = new Conversion(value, from, to, 0);
                double result = convert(c);

                history.add(new Conversion(value, from, to, result));

                System.out.println("Result: " + result + " " + to);

            } catch (InvalidUnitException | java.util.InputMismatchException e) {
                System.out.println("Error: " + e.getMessage());

                if (sc.hasNext())
                    sc.next();
            }
        }

        history.display();
    }
}