import java.util.Scanner;

public class RestaurantBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter price of Meal 1: ");
        double m1 = sc.nextDouble();

        System.out.print("Enter price of Meal 2: ");
        double m2 = sc.nextDouble();

        System.out.print("Enter price of Meal 3: ");
        double m3 = sc.nextDouble();

        double totalPrice = m1 + m2 + m3;
        double vat = totalPrice * 0.14; // ضريبة 14%
        double finalPrice = totalPrice + vat;

        System.out.printf("Total Price: $%.2f%n", totalPrice);
        System.out.printf("VAT (14%%)  : $%.2f%n", vat);
        System.out.printf("Final Price: $%.2f%n", finalPrice);
    }
}