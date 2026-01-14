import java.util.Scanner;

public class Inventory {

    static class Product {
        int id;
        String name;
        int quantity;
        double price;
        Product next;

        Product(int id, String name, int quantity, double price) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
            this.price = price;
            this.next = null;
        }
    }

    static class StackNode {
        Product product;
        StackNode next;

        StackNode(Product product) {
            this.product = product;
        }
    }

    static class QueueNode {
        String productName;
        QueueNode next;

        QueueNode(String productName) {
            this.productName = productName;
        }
    }

    static Product head = null;
    static StackNode stackTop = null;
    static QueueNode front = null, rear = null;

    static Scanner sc = new Scanner(System.in);

    static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        Product newProduct = new Product(id, name, qty, price);

        if (head == null) {
            head = newProduct;
        } else {
            Product temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newProduct;
        }

        System.out.println("Product added successfully");
    }

    static void displayProducts() {
        if (head == null) {
            System.out.println("Inventory is empty");
            return;
        }

        Product temp = head;
        System.out.println("\nID\tName\tQty\tPrice");
        while (temp != null) {
            System.out.println(temp.id + "\t" + temp.name + "\t" +
                    temp.quantity + "\t" + temp.price);
            temp = temp.next;
        }
    }

    static void searchProduct() {
        System.out.print("Enter Product ID to search: ");
        int id = sc.nextInt();

        Product temp = head;
        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Product Found: " + temp.name);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Product not found");
    }

    static void deleteProduct() {
        System.out.print("Enter Product ID to delete: ");
        int id = sc.nextInt();

        Product temp = head, prev = null;

        while (temp != null && temp.id != id) {
            prev = temp;
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Product not found");
            return;
        }

        StackNode sn = new StackNode(temp);
        sn.next = stackTop;
        stackTop = sn;

        if (prev == null)
            head = temp.next;
        else
            prev.next = temp.next;

        System.out.println("Product deleted");
    }

    static void undoDelete() {
        if (stackTop == null) {
            System.out.println("Nothing to undo");
            return;
        }

        Product p = stackTop.product;
        stackTop = stackTop.next;

        p.next = head;
        head = p;

        System.out.println("Delete undone");
    }

    static void requestRestock() {
        sc.nextLine();
        System.out.print("Enter Product Name for Restock: ");
        String name = sc.nextLine();

        QueueNode qn = new QueueNode(name);

        if (rear == null) {
            front = rear = qn;
        } else {
            rear.next = qn;
            rear = qn;
        }

        System.out.println("Restock request added");
    }

    static void processRestock() {
        if (front == null) {
            System.out.println("No restock requests");
            return;
        }

        System.out.println("Restocking product: " + front.productName);
        front = front.next;

        if (front == null)
            rear = null;
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- Inventory Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. Display Products");
            System.out.println("3. Search Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Undo Delete");
            System.out.println("6. Restock Request");
            System.out.println("7. Process Restock");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: addProduct(); break;
                case 2: displayProducts(); break;
                case 3: searchProduct(); break;
                case 4: deleteProduct(); break;
                case 5: undoDelete(); break;
                case 6: requestRestock(); break;
                case 7: processRestock(); break;
                case 0: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice");
            }
        } while (choice != 0);
    }
}
