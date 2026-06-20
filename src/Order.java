import items.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Order {
    public static void main(String[] args) {

        System.out.println("**** Welcome to our Cafe ****");
        System.out.println("==================================");
        Scanner sc = new Scanner(System.in);
        double bill = 0;

        ArrayList<Food> item = new ArrayList<>();
        while (true) {


                System.out.println("Press: \n 1 for Pizza \n 2 for Burger \n 3 for Fries \n 4 for exit");
                int choice = sc.nextInt();

                if (choice == 4) {
                    return;
                }
                System.out.println("Enter Quantity...");
                int qua = sc.nextInt();


                switch (choice) {
                    case 1:
                        Pizza p1 = new Pizza("Onion Pizza", qua);
                        bill += p1.calculatePrice();
                        item.add(p1);

                        break;
                    case 2:
                        Burger b1 = new Burger("Aloo Tikki Burger", qua);
                        bill += b1.calculatePrice();
                        item.add(b1);
                        break;
                    case 3:
                        Fries f1 = new Fries("Salted Fries", qua);
                        bill += f1.calculatePrice();
                        item.add(f1);
                        break;
                    case 4:
                        return;

                    default:
                        System.out.println("... Press valid key...");
                }


            System.out.println("to continue order press y or to generate bill press n");
            String c = sc.next();
            if (c.equals("n")) {

                System.out.println("_________Bill_________");
                for (Food i : item) {
                    System.out.println(i.name + " = " + i.calculatePrice());

                }
                System.out.println("_______________________");
                System.out.println("Total = " + bill);
                break;
            }

        }
    }
}
