package order;

import java.util.List;

public class OrderProcessor {
    public static void run() {

        List<Order> orders = List.of(
                new Order(1, "Alice", 7000, "ONLINE"),
                new Order(2, "Bob", 3000, "OFFLINE"),
                new Order(3, "Charlie", 9000, "ONLINE"),
                new Order(4, "David", 2000, "OFFLINE")
        );

        double totalRevenue = orders.stream()
                .mapToDouble(Order::amount)
                .sum();

        System.out.println("Total Revenue: " + totalRevenue);

        System.out.println("Premium Orders:");

        orders.stream()
                .filter(o -> o.amount() > 5000)
                .forEach(System.out::println);

        System.out.println("\nDiscount Calculation:");

        orders.forEach(order -> {

            double discount = switch (order.type()) {
                case "ONLINE" -> order.amount() * 0.10;
                case "OFFLINE" -> order.amount() * 0.05;
                default -> 0;
            };

            System.out.println("Order " + order.id() + " Discount: " + discount);
        });
    }
}
