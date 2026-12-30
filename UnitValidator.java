public class UnitValidator {

    public String getCategory(String unit) throws InvalidUnitException {

        if (unit.equals("m") || unit.equals("km") || unit.equals("cm"))
            return "length";

        if (unit.equals("kg") || unit.equals("g") || unit.equals("mg"))
            return "weight";

        if (unit.equals("c") || unit.equals("f") || unit.equals("k"))
            return "temperature";

        throw new InvalidUnitException("Unknown unit: " + unit);
    }

    public double getFactor(String unit) throws InvalidUnitException {

        switch (unit) {
            case "m":  return 1.0;
            case "km": return 1000.0;
            case "cm": return 0.01;

            case "kg": return 1.0;
            case "g":  return 0.001;
            case "mg": return 0.000001;

            default:
                throw new InvalidUnitException("Invalid unit: " + unit);
        }
    }
}