/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quickcart;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class QuickCartFileCheck {

    public static void main(String[] args) {

        String fileName = "products.csv";

        try {
            BufferedReader reader =
                    new BufferedReader(new FileReader(fileName));

            String line = reader.readLine();

            while (line != null) {
                System.out.println(line);
                line = reader.readLine();
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Unable to read the file.");
        }
    }
}