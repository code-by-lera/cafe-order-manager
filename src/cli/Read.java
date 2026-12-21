package cli;

import java.util.Scanner;

public class Read {
    Scanner scanner = new Scanner(System.in);
    public int readInt(String message){
        while(true) {
            System.out.print(message);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    public double readDouble(String message){
        while(true) {
            System.out.print(message);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    public String readString(String message) {
        while (true) {
            System.out.print(message);
            String line = scanner.nextLine().trim();
            if (!line.isBlank()) {
                return line;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    public boolean readYesNo(String message){
        System.out.print(message);
        String line = scanner.nextLine().trim();
        return line.equalsIgnoreCase("y");
    }

    public int readPositiveInt(String message) {
        while (true) {
            int number = readInt(message);
            if (number > 0) {
                return number;
            }
            System.out.println("The number must be positive.");
        }
    }

    public double readPositiveDouble(String message) {
        while (true) {
            double number = readDouble(message);
            if (number >= 0) {
                return number;
            }
            System.out.println("The value cannot be negative.");
        }
    }
}
