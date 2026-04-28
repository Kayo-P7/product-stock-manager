package application;

import model.entities.Unitario;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter with path: ");
        String strpath = sc.nextLine();
        File file = new File(strpath);

        List<Unitario> list = new ArrayList<>();
        System.out.print("Enter with quantity products: ");
        Integer quantityProduct = sc.nextInt();
        for (int i = 0; i < quantityProduct; i++) {
            sc.nextLine();
            System.out.println("Product #" + (i + 1) + ": ");
            System.out.println("Product Name: ");
            String name = sc.nextLine();
            System.out.println("Product Value: ");
            Double value = sc.nextDouble();
            System.out.println("Product Quantity: ");
            Integer quantity = sc.nextInt();

            Unitario unit = new Unitario(name, value, quantity);
            System.out.println(unit);

            list.add(unit);

            try (BufferedWriter brw = new BufferedWriter(new FileWriter(file, true))) {
                for(Unitario l : list) {
                    brw.write(l.toString());
                    brw.newLine();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());

            }

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String f = "/home/kayo/Documentos/out/summary.csv";
                while ((f = br.readLine()) != null) {
                    System.out.println(f);
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());

            }
        }
    }
}
