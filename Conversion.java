public class Conversion {

    private double value;
    private String fromUnit;
    private String toUnit;
    private double result;

    public Conversion(double value, String fromUnit, String toUnit, double result) {
        this.value = value;
        this.fromUnit = fromUnit;
        this.toUnit = toUnit;
        this.result = result;
    }

    public double getValue() {
        return value;
    }

    public String getFromUnit() {
        return fromUnit;
    }

    public String getToUnit() {
        return toUnit;
    }

    public double getResult() {
        return result;
    }

    public String toString() {
        return value + " " + fromUnit + " = " + result + " " + toUnit;
    }
}