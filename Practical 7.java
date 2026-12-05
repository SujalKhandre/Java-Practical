
import java.util.Scanner;

interface Electricity {
    double calculateBill(int units);
}

class Domestic implements Electricity {
    public double calculateBill(int units) {
        return units * 5.0;
    }
}

class Commercial implements Electricity {
    public double calculateBill(int units) {
        return units * 10.0;
    }
}

class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Domestic");
        System.out.println("2. Commercial");

        System.out.print("Enter customer type: ");
        int choice = sc.nextInt();

        System.out.print("Enter electricity units: ");
        int units = sc.nextInt();

        try {
            if (units < 0)
                throw new IllegalArgumentException("Invalid units!");

            Electricity e;

            if (choice == 1) {
                e = new Domestic();
            } else if (choice == 2) {
                e = new Commercial();
            } else {
                throw new IllegalArgumentException("Invalid customer type!");
            }

            System.out.println("Electricity Bill = Rs. " +
                               e.calculateBill(units));

        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }

        sc.close();
    }
}
