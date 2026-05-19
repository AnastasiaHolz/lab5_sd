import java.util.Scanner;


class Payment {

    private String customerName;
    private double totalAmount;


    public Payment(String customerName) {
        this.customerName = customerName;
        this.totalAmount = 0;
    }


    public void addProduct(String productName, double price, int quantity) {

        Cart cart = new Cart(productName, price, quantity);

        cart.showProductInfo();

        totalAmount += cart.calculateCost();
    }


    public void showPaymentInfo() {

        System.out.println("\nInfo about Payment");
        System.out.println("Customer: " + customerName);
        System.out.println("Total amount: " + totalAmount + " UAH");
    }

    class Cart {

        private String productName;
        private double price;
        private int quantity;

        public Cart(String productName, double price, int quantity) {

            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        public double calculateCost() {
            return price * quantity;
        }

        public void showProductInfo() {

            System.out.println("\nProduct added to cart:");
            System.out.println("Product name: " + productName);
            System.out.println("Price: " + price + " UAH");
            System.out.println("Quantity: " + quantity);
            System.out.println("Total cost: " + calculateCost() + " UAH");
        }
    }
}


public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("System for managing payments in a store");

        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();


        Payment payment = new Payment(customerName);

        System.out.print("How many products do you want to add? ");
        int count = scanner.nextInt();

        scanner.nextLine();

        for (int i = 1; i <= count; i++) {

            System.out.println("\n--- Product " + i + " ---");

            System.out.print("Enter product name: ");
            String productName = scanner.nextLine();

            System.out.print("Enter product price: ");
            double price = scanner.nextDouble();

            System.out.print("Enter quantity: ");
            int quantity = scanner.nextInt();

            scanner.nextLine();

            payment.addProduct(productName, price, quantity);
        }

        payment.showPaymentInfo();


        System.out.println("\n SEARCH INFORMATION");

        System.out.print("Enter minimum purchase amount: ");
        double searchAmount = scanner.nextDouble();

        if (searchAmount > 0) {
            System.out.println("Search completed successfully.");
        } else {
            System.out.println("Invalid value.");
        }

        scanner.close();
    }
}