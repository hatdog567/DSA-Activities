//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int transactionCount = 0;
        double totalCollection = 0;
        char response;

        do {
            System.out.print("\n      HIJK PORTAL SERVICES");
            System.out.println("\n    ROXAS BOULEVARD, MANILA");

            System.out.println("\nCITIES: \tCHARGES:");
            System.out.println("1 – MANILA \t175");
            System.out.println("2 – PASAY \t150");
            System.out.println("3 – QUEZON \t200");
            System.out.println("4 – TAGUIG \t250");
            System.out.println("5 – MAKATI \t275");

            System.out.print("\nENTER CITY NUMBER?:       ");
            int city_Num = scan.nextInt();

            double charge = getCityCharge(city_Num);
            charge = addExpressCharge(scan, charge);

            System.out.println("----------------------------------------");
            System.out.printf("TOTAL CHARGE:              %.2f\n", charge);

            totalCollection += charge;
            transactionCount++;

            System.out.print("PROCESS ANOTHER? (Y/N):     ");
            response = scan.next().toUpperCase().charAt(0);

        } while (response == 'Y');

        System.out.println("----------------------------------------");
        System.out.printf("\nTOTAL COLLECTION FOR THE DAY: %.2f\n", totalCollection);
        System.out.println("TOTAL NO. OF TRANSACTION:      "+ transactionCount);
        System.out.println("GERALDO, WENCY A.");
    }

    // ---------------- PROCESS METHODS ONLY ----------------

    public static double getCityCharge(int city_Num) {
        switch (city_Num) {
            case 1: return 175;
            case 2: return 150;
            case 3: return 200;
            case 4: return 250;
            case 5: return 275;
            default:
                System.out.println("Invalid city. Charge = 0.");
                return 0;
        }
    }

    public static double addExpressCharge(Scanner scan, double charge) {
        System.out.print("EXPRESS DELIVERY? (Y/N): ");
        char express = scan.next().toUpperCase().charAt(0);

        if (express == 'Y') {
            charge += 150.00;
        }
        return charge;
    }
}
