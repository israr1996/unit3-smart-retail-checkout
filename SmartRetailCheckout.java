import java.util.Scanner;

public class SmartRetailCheckout {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Smart Retail Checkout ===");

        System.out.print("Category (G/E/C/H): ");
        char category = Character.toUpperCase(input.next().charAt(0));

        System.out.print("Quantity: ");
        int qty = input.nextInt();

        if (qty <= 0) {
            System.out.println("Error: Quantity must be greater than 0.");
            return;
        }

        System.out.print("Unit Price: ");
        double price = input.nextDouble();

        if (price <= 0) {
            System.out.println("Error: Price must be greater than 0.");
            return;
        }

        System.out.print("Member? (Y/N): ");
        boolean isMember =
                Character.toUpperCase(input.next().charAt(0)) == 'Y';

        System.out.print("Clearance item? (Y/N): ");
        boolean isClearance =
                Character.toUpperCase(input.next().charAt(0)) == 'Y';

        input.nextLine();

        System.out.print("Coupon Code (or press Enter): ");
        String coupon = input.nextLine().trim().toUpperCase();

        double subtotal = qty * price;

        double baseDiscountRate;

        if (qty >= 20) {
            baseDiscountRate = 0.12;
        }
        else if (qty >= 10) {
            baseDiscountRate = 0.07;
        }
        else if (qty >= 5) {
            baseDiscountRate = 0.03;
        }
        else {
            baseDiscountRate = 0.0;
        }

        double discountRate = baseDiscountRate;

        if (isMember && subtotal >= 200) {
            discountRate += 0.05;
        }

        double discountedSubtotal = subtotal;

        if (discountRate > 0) {
            discountedSubtotal =
                    subtotal - (subtotal * discountRate);
        }

        if (coupon.equals("SAVE10") && !isClearance) {
            discountedSubtotal =
                    Math.max(0, discountedSubtotal - 10);
        }

        double taxRate;

        switch (category) {
            case 'G':
                taxRate = 0.00;
                break;

            case 'E':
                taxRate = 0.08;
                break;

            case 'C':
                taxRate = 0.06;
                break;

            case 'H':
                taxRate = 0.05;
                break;

            default:
                taxRate = 0.07;
        }

        double tax = discountedSubtotal * taxRate;
        double finalTotal = discountedSubtotal + tax;

        boolean highRisk =
                (subtotal > 1000 && !isMember)
                || qty > 50
                || (price > 500 && category == 'E');

        String riskLabel =
                highRisk ? "HIGH_RISK" : "NORMAL";

        System.out.println("\n--- Receipt ---");
        System.out.printf("Category: %c%n", category);
        System.out.printf("Qty: %d%n", qty);
        System.out.printf("Unit Price: $%.2f%n", price);
        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.printf("Discount Rate: %.0f%%%n",
                discountRate * 100);
        System.out.printf("After Discounts: $%.2f%n",
                discountedSubtotal);
        System.out.printf("Tax Rate: %.0f%%%n",
                taxRate * 100);
        System.out.printf("Tax: $%.2f%n", tax);
        System.out.printf("Final Total: $%.2f%n",
                finalTotal);
        System.out.println("Risk Flag: " + riskLabel);

        input.close();
    }
}
