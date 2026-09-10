package quickcart;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class QuickCart {

    public static void main(String[] args) {

        String fileName = "products.csv";

        try {
            BufferedReader reader =
                    new BufferedReader(new FileReader(fileName));

            String header = reader.readLine();
            String line = reader.readLine();

            if (line != null) {

                String[] fields = line.split(",");

                int productId = Integer.parseInt(fields[0]);
                String productName = fields[1];
                double productPrice =
                        Double.parseDouble(fields[2]);
                int quantityInStock =
                        Integer.parseInt(fields[3]);

                int quantitySold = 7;
                double totalSales = 0;

                System.out.println("Product ID: " + productId);
                System.out.println("Product Name: " + productName);
                System.out.println("Product Price: " + productPrice);
                System.out.println("Quantity in Stock: " + quantityInStock);
                System.out.println();

                for (int saleNumber = 1;
                     saleNumber <= 4;
                     saleNumber++) {

                    System.out.println("Sale " + saleNumber);
                    System.out.println(
                            "Quantity requested: " + quantitySold);

                    if (quantityInStock >= quantitySold) {

                        double saleAmount =
                                productPrice * quantitySold;

                        double discount;

                        if (saleAmount < 2000) {
                            discount = 0;
                        } else if (saleAmount < 3000) {
                            discount = 100;
                        } else if (saleAmount < 4000) {
                            discount = 200;
                        } else {
                            discount = 300;
                        }

                        double deliveryFee;

                        if (saleAmount < 2500) {
                            deliveryFee = 150;
                        } else if (saleAmount < 4000) {
                            deliveryFee = 100;
                        } else {
                            deliveryFee = 50;
                        }

                        double finalAmount =
                                saleAmount
                                - discount
                                + deliveryFee;

                        quantityInStock =
                                quantityInStock
                                - quantitySold;

                        totalSales =
                                totalSales + saleAmount;

                        System.out.println(
                                "Sale amount: " + saleAmount);
                        System.out.println(
                                "Discount: " + discount);
                        System.out.println(
                                "Delivery fee: " + deliveryFee);
                        System.out.println(
                                "Final amount: " + finalAmount);
                        System.out.println(
                                "Remaining stock: "
                                + quantityInStock);
                        System.out.println(
                                "Running sales total: "
                                + totalSales);

                    } else {
                        System.out.println("Not enough stock.");
                        System.out.println(
                                "Remaining stock: "
                                + quantityInStock);
                        System.out.println(
                                "Running sales total: "
                                + totalSales);
                    }

                    System.out.println();
                }
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Unable to read the file.");
        }
    }
}