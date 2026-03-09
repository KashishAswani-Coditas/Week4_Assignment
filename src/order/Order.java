package order;

public record Order (

            int id,
            String customerName,
            double amount,
            String type

){}