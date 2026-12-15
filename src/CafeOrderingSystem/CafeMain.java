/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package CafeOrderingSystem;


import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
public class CafeMain {

    private static Menu[] menuItems = new Menu[100]; 
    private static int menuCount = 0; 
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            CafeSystemGUI Frame = new CafeSystemGUI();
            Frame.setVisible(true);
            Frame.pack();
            Frame.setLocationRelativeTo(null); 
            displayMainMenu();
            choice = getIntInput();
            switch (choice) {
                case 1:
                    customerPage();
                    break;
                case 2:
                    staffPage();
                    break;
                case 0:
                    System.out.println("Exiting the system...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }
        } while (choice != 0);
    }

    public static void displayMainMenu() {
        System.out.println("Welcome to Cafe Ordering System");
        System.out.println("1. Customer Page");
        System.out.println("2. Staff Page");
        System.out.println("0. Exit");
        System.out.print("\nEnter your choice: ");
    }

    public static void customerPage() {
        Customer customer = new Customer(null);
        int customerChoice;
        do {
            System.out.println("\n====== Customer Page ======");
            System.out.println("1. View Menu");
            System.out.println("2. Add Item");
            System.out.println("3. Remove Item");
            System.out.println("4. View Cart");
            System.out.println("5. Place Order");
            
            System.out.println("0. Return to Main Menu");
            System.out.print("\nEnter your choice: ");
            customerChoice = getIntInput();

            switch (customerChoice) {
                case 1:
                    customer.getViewMenu(menuItems, menuCount);
                    break;
                case 2:
                     if (menuCount > 0) {
                    customer.getAddItem(menuItems, menuCount);
                } else {
                    System.out.println("\nCannot add item. The menu is empty.");
                }
                break;
                case 3:
                    customer.getRemoveItem();
                    break;
                case 4:
                    customer.getViewOrders(menuItems, menuCount);
                    break;
                case 5:
                    customer.getPlaceOrder(menuItems, menuCount);
                    break;
                case 0:
                    System.out.println("\nReturning to Main Menu...");
                break;
                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }

        } while (customerChoice != 0);
    }

    public static void staffPage() {
        Staff staff = new Staff();
        int staffChoice;

        do {
            System.out.println("\n====== Staff Page ======");
            System.out.println("1. Add Menu Item");
            System.out.println("2. Remove Menu Item");
            System.out.println("3. Edit Menu Item");
            System.out.println("4. View Menu");
            System.out.println("0. Return to Main Menu");
            System.out.print("\nEnter your choice: ");
            staffChoice = getIntInput();

            switch (staffChoice) {
                case 1:
                    System.out.println("Select category:");
                    System.out.println("1. Food");
                    System.out.println("2. Drink");
                    System.out.print("\nEnter the category:");
                    int categoryChoice = getIntInput(); 
                    staff.getAddMenuItem(menuItems, menuCount, categoryChoice); 
                    menuCount++; 
                    break; 
                case 2:
                    staff.getRemoveMenuItem(menuItems, menuCount);
                    menuCount--; 
                    break;
                case 3:
                    staff.getEditMenuItem(menuItems, menuCount);
                    break;
                case 4:
                    staff.getViewMenu(menuItems, menuCount);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (staffChoice != 0);
    }

    
    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
}



    
    

