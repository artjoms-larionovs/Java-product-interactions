import java.util.HashMap;
import java.util.LinkedList;
import java.util.Scanner;

class Product {
    String name;
    double price;
    int quantity;

    Product(String n, double c, int d) {
        name = n;
        price = c;
        quantity = d;
    }
    // template for how to input information
    static Product inputProduct(Scanner sc) {
        System.out.print("name: ");
        String n = sc.next();
        System.out.print("price: ");
        double c = sc.nextDouble();
        System.out.println("quantity: ");
        int d = sc.nextInt();
        return new Product(n, c, d);
    }
    //template for how to output information
    void outputProduct() {
        System.out.printf("%-20s%-10.2f%-10d\n", name, price, quantity);
    }


}

public class Main {
    public static Scanner sc;
    public static void main(String[] args) {
        HashMap<String, LinkedList<Product>> orders =
                new HashMap<String, LinkedList<Product>>();

        sc = new Scanner(System.in);
        String cmd = "";
        //processes commands until the user enters "done"
        while (!cmd.equals("done")) {
            System.out.print("command:> ");
            cmd = sc.next();
            switch (cmd) {
                case "add":
                    add(orders);
                    break;

                case "print":
                    print(orders);
                    break;

                case "done":
                    System.out.println("good bye");
                    break;
                case "sum":
                    sum(orders);
                    break;
                case "inc":
                    inc(orders);
                    break;
                case "del":
                    del(orders);
                    break;
                default:
                    System.out.println("unknown command");
                    break;
            }
        }

        sc.close();
    }
    //Add one more item to the group
    public static void add(HashMap<String, LinkedList<Product>> orders) {
        LinkedList<Product> basket;

        System.out.print("Client ID: ");
        String id = sc.next();
        Product p = Product.inputProduct(sc);
        basket = orders.get(id);
        if (basket != null) {
            basket.add(p);
        } else {
            basket = new LinkedList<Product>();
            basket.add(p);
            orders.put(id, basket);
        }

    }
    // output all products
    public static void print(HashMap<String, LinkedList<Product>> orders) {
        LinkedList<Product> basket;

        for (String id : orders.keySet()) {
            System.out.println("ID: " + id);
            basket = orders.get(id);
            String str = String.format(
                    "%-20s%-10s%-10s", "name", "price", "quantity");
            System.out.println(str);
            for (Product product : basket) {
                product.outputProduct();
            }
        }
        System.out.println();
    }
    //outputs the total price of the corresponding customer order
    public static void sum(HashMap<String, LinkedList<Product>> orders) {
        LinkedList<Product> basket;

        System.out.print("Client ID: ");
        String id1 = sc.next();
        boolean clients = false;
        for (String id : orders.keySet()) {
            if (id.equals(id1)) {
                clients = true;
                basket = orders.get(id);
                double sum = 0;
                for (Product product : basket) {
                    sum += product.price*product.quantity;
                }

                System.out.println(sum);

            }
        }
        if (clients==false) {
            System.out.println("unknown client");
        }


    }
    // Add the product quantity based on its ID and name
    public static void inc(HashMap<String, LinkedList<Product>> orders) {
        LinkedList<Product> basket;
        System.out.print("Client ID: ");
        String id1 = sc.next();

        boolean clients = false;
        boolean products = false;
        for (String id : orders.keySet()) {
            if (id.equals(id1)) {
                System.out.print("Product name: ");
                String name1 = sc.next();
                clients = true;
                basket = orders.get(id);
                for (Product product : basket) {
                    if (product.name.equals(name1)) {
                        product.quantity++;
                        products = true;
                    }
                }

            }
        }
        if (clients==false) {
            System.out.println("unknown client");
        }
        else if (products==false) {
            System.out.println("not found");
        }
    }
    // delete products by ID and name
    public static void del(HashMap<String, LinkedList<Product>> orders) {
        LinkedList<Product> basket;

        System.out.print("Client ID: ");
        String id1 = sc.next();

        boolean clients = false;
        boolean products = false;
        for (String id : orders.keySet()) {
            if (id.equals(id1)) {
                System.out.print("Product name: ");
                String name1 = sc.next();
                clients = true;
                basket = orders.get(id);
                for (Product product : basket) {
                    if (product.name.equals(name1)) {
                        basket.remove(product);
                        products = true;
                    }
                }
            }
        }
        if (clients==false) {
            System.out.println("unknown client");
        }
        else if (products==false) {
            System.out.println("not found");
        }



    }

}
