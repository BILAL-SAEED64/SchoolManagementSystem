package schoolmanagement;

import java.util.Scanner;

public final class InputHelper {
    private static final Scanner SC = new Scanner(System.in);
    private InputHelper() {}

    public static String read(String prompt) {
        System.out.print(prompt);
        return SC.nextLine().trim();
    }

    public static String required(String prompt) {
        while (true) {
            String value = read(prompt);
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    public static int integer(String prompt, int min, int max) {
        while (true) {
            try {
                int value = Integer.parseInt(read(prompt));
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) {}
            System.out.println("Enter a whole number from " + min + " to " + max + ".");
        }
    }

    public static double decimal(String prompt, double min) {
        while (true) {
            try {
                double value = Double.parseDouble(read(prompt));
                if (Double.isFinite(value) && value >= min) return value;
            } catch (NumberFormatException ignored) {}
            System.out.println("Enter a valid number greater than or equal to " + min + ".");
        }
    }

    public static boolean confirm(String prompt) {
        return read(prompt + " (y/n): ").equalsIgnoreCase("y");
    }
}
