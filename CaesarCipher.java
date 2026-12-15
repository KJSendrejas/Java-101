import java.util.Scanner;



public class CaesarCipher {



public static void main(String[] args) {

Scanner scan = new Scanner(System.in);



System.out.print("Customer Name: ");

String name = scan.nextLine();

System.out.print("Order Number: ");

String num = scan.nextLine();





System.out.println("\n========================================");

System.out.println("\t\tMENU");

System.out.println("========================================");



System.out.println("\n1 - Chicken Meal :PHP 150.00");

System.out.println("2 - Beef Meal    :PHP 200.00");

System.out.println("3 - Fish Meal    :PHP 180.00");



System.out.print("\nEnter Order (1-3): ");

int order = scan.nextInt();

System.out.print("Quantity: ");

int quantity = scan.nextInt();



System.out.println("\n========================================");

System.out.println("\tRESTAURANT ORDERING SYSTEM");

System.out.println("========================================");



System.out.println("\nCUSTOMER INFORMATION");



System.out.printf("\nCustomer Name    : %s", name);

System.out.printf("\nOrder Number     : %s", num);



System.out.println("\n========================================");

System.out.println("\t\tMENU");

System.out.println("========================================");



System.out.println("\n1 - Chicken Meal :PHP 150.00");

System.out.println("2 - Beef Meal    :PHP 200.00");

System.out.println("3 - Fish Meal    :PHP 180.00");





System.out.println("========================================");

System.out.println("\t     ORDER DETAILS");

System.out.println("========================================");



String selected = "";

double price = 0;



if (order == 1) {

selected = "Chicken Meal";

price = 150;

} else if (order == 2) {

selected = "Beef Meal";

price = 200;

} else if (order == 3) {

selected = "Fish Meal";

price = 180;

}



double subtotal = quantity * price;

double discount = 0, delFee = 0;



if (subtotal >= 1000) {

discount = subtotal * 0.1;

} else if (subtotal >= 500) {

discount = subtotal * 0.05;

} else {

discount = 0;

}



if (subtotal < 500) {

delFee = 50;

} else {

delFee = 0;

}





System.out.printf("\nSelected Meal \t:%s", selected);

System.out.printf("\nQuantity \t:%d", quantity);

System.out.printf("\nPrice per Meal \t:PHP %,.2f", price);



System.out.println("\n--------------------------------------");

System.out.printf("Subtotal: \t:PHP %,.2f", subtotal);

System.out.printf("\nDiscount (10%%)  :PHP %,.2f", discount);

System.out.printf("\nDelivery Fee: \t:PHP %,.2f", delFee);



double finalAmount = subtotal - discount + delFee;



System.out.println("\n--------------------------------------");

System.out.printf("FINAL AMOUNT \t:PHP %,.2f", finalAmount);

System.out.println("\n========================================");

System.out.println("\tThank you for ordering!");

System.out.println("========================================");





scan.close();



}



}