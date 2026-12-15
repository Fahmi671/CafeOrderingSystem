/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CafeOrderingSystem;

import java.util.Scanner;


public class Payment {
    private double Amount;
    private String PaymentMethod;
    
    public Payment(double Amount, String PaymentMethod){
        this.Amount = Amount;
        this.PaymentMethod = PaymentMethod;
    }

    public Double getAmount() {
        return Amount;
    }

    public void setAmount(double Amount) {
        this.Amount = Amount;
    }
    
    public String getPaymentMethod() {
        return PaymentMethod;
    }

    public void setPaymentMethod(String PaymentMethod) {
        this.PaymentMethod = PaymentMethod;
    }

    public void displayReceipt() {
        System.out.println("Payment Details:");
        System.out.printf("Amount: RM%.2f%n2", Amount);
        System.out.println("Payment Method: " + PaymentMethod);
        System.out.println("Please Pay At The Counter");
    }
    
    public void getSelectPaymentMethod(){
        System.out.println("\nSelect Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. Debit Card");
        System.out.println("3. Cash");
        System.out.print("Enter your choice (1-3): ");

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                PaymentMethod = "Credit Card";
                break;
            case 2:
                PaymentMethod = "Debit Card";
                break;
            case 3:
                PaymentMethod = "Cash";
                break;
            default:
                System.out.println("Invalid choice. Defaulting to Cash.");
                PaymentMethod = "Cash";
                break;
        }
    }
}
