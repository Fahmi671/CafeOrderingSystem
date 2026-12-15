/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CafeOrderingSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Staff {
    private int StaffID;
    private String StaffName;
    private String StaffEmail;
    private List<Menu> MenuItem;
    private Scanner scanner = new Scanner(System.in);
    
    
    public Staff(int StaffID, String StaffName, String StaffEmail){
        this.StaffID = StaffID;
        this.StaffName = StaffName;
        this.StaffEmail = StaffEmail;
        this.MenuItem = new ArrayList<>();
    }

    Staff() {
        
    }

    public int getStaffID() {
        return StaffID;
    }

    public void setStaffID(int StaffID) {
        this.StaffID = StaffID;
    }

    public String getStaffName() {
        return StaffName;
    }

    public void setStaffName(String StaffName) {
        this.StaffName = StaffName;
    }

    public String getStaffEmail() {
        return StaffEmail;
    }

    public void setStaffEmail(String StaffEmail) {
        this.StaffEmail = StaffEmail;
    }
    
    public void getAddMenuItem(Menu[] menuItems, int menuCount,int categoryChoice){
      

        System.out.print("Enter item ID(F for Food and D for Drink): ");
        String itemID = scanner.nextLine();
        System.out.print("Enter item name: ");
        String itemName = scanner.nextLine();
        System.out.print("Enter price: ");
        double price = Double.parseDouble(scanner.nextLine());
        

        
        if (categoryChoice == 1){ 
            System.out.print("Enter description: ");
            String description = scanner.nextLine();
            menuItems[menuCount] = new Food(itemID, itemName, price, description);
            System.out.println("Food item '" + itemName + "' added successfully.");
        } else if (categoryChoice == 2) { 
            System.out.print("Enter type: ");
            String type = scanner.nextLine(); 
            menuItems[menuCount] = new Drink(price, type, itemID, itemName);
            System.out.println("Drink item '" + itemName + "' added successfully.");
        } else {
            System.out.println("Invalid category choice. Item not added.");
            return;
        }
    }


    public void getViewMenu(Menu[] MenuItem, int menuCount){
        if (menuCount == 0) {
            System.out.println("\nThe menu is currently empty.");
        } else {
            System.out.println("\nMenu Items:");
            for (int i = 0; i < menuCount; i++) {
                MenuItem[i].getDisplayMenuItem();
                System.out.println();
            }
        }
    }
    public void getRemoveMenuItem(Menu[] MenuItem, int menuCount){
        System.out.print("Enter the Item ID to remove: ");
        String itemID = scanner.nextLine();
        boolean found = false;

        
        for (int i = 0; i < menuCount; i++){
            if (MenuItem[i].getItemID().equals(itemID)){
              
                for (int j = i; j < menuCount - 1; j++){
                    MenuItem[j] = MenuItem[j + 1];
                }
                MenuItem[menuCount - 1] = null; 
                System.out.println("Menu item with ID '" + itemID + "' removed successfully.");
                found = true;
                break;
            }
        }

        if (!found){
            System.out.println("Item with ID '" + itemID + "' not found.");
        }
    }
    public void getEditMenuItem(Menu[] menuItems, int menuCount){
        System.out.print("Enter item ID to edit: ");
        String itemId = scanner.nextLine();

        if (!itemId.startsWith("F") && !itemId.startsWith("D")){
            System.out.println("Invalid item ID. Please enter an ID that starts with 'F' or 'D'.");
            return;
        }


        for (int i = 0; i < menuCount; i++){
            if (menuItems[i].getItemID().equals(itemId)){
                System.out.print("Enter new price: ");
                double newPrice = getDoubleInput(); 
                
                menuItems[i].setItemPrice(newPrice); 

                if (itemId.startsWith("F")){
                    System.out.print("Enter new description: ");
                    String newDescription = scanner.nextLine();
                    ((Food) menuItems[i]).setDescription(newDescription); 
                } else if (itemId.startsWith("D")){
                    System.out.print("Enter new type: ");
                    String newType = scanner.nextLine();
                    ((Drink) menuItems[i]).setType(newType); 
                }

                System.out.println("Menu item updated successfully.");
                return;
            }
        }

        System.out.println("Item ID not found.");
    }


    private double getDoubleInput(){
        while (true) {
            try {
                String input = scanner.nextLine(); 
                return Double.parseDouble(input); 
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number: ");
            }
        }
    }
}
