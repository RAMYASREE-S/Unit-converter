import java.util.ArrayList;

public class ConversionHistory {

    private ArrayList<Conversion> records = new ArrayList<>();

    public void add(Conversion conversion) {
        records.add(conversion);
    }

    public void display() {

        System.out.println("\nConversion History:");

        for (Conversion conversion : records) {
            System.out.println(conversion);
        }
    }
}