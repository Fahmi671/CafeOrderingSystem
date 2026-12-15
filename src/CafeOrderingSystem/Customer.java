/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CafeOrderingSystem;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Customer {
    private int CustomerID;
    private String CustomerName;
    private int PhoneNumber;
    private final ArrayList<Order> CustOrder;
    private List<Order> orders = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    
    
    
    public Customer(int CustomerID, String CustomerName, int PhoneNumber, Order CustOrder){
        this.CustomerID = CustomerID;
        this.CustomerName = CustomerName;
        this.PhoneNumber = PhoneNumber;
        this.CustOrder = new ArrayList<>();
    }
    public Customer(java.util.ArrayList<CafeOrderingSystem.Order> CustOrder) {
        this.orders = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.CustOrder = CustOrder;
    }

    public int getCustomerID() {
        return CustomerID;
    }

    public void setCustomerID(int CustomerID) {
        this.CustomerID = CustomerID;
    }

    public String getCustomerName() {
        return CustomerName;
    }

    public void setCustomerName(String CustomerName) {
        this.CustomerName = CustomerName;
    }

    public int getPhoneNumber() {
        return PhoneNumber;
    }

    public void setPhoneNumber(int PhoneNumber) {
        this.PhoneNumber = PhoneNumber;
    }

    public void getViewMenu(Menu[] CustOrder, int menuCount){
        if (menuCount == 0) {
            System.out.println("The menu is currently empty.");
            return;
        } else {
            System.out.println("Menu Items:");
            for (int i = 0; i < menuCount; i++) {
                CustOrder[i].getDisplayMenuItem();
                System.out.println();
            }
        }
    }
    
    
    public void getAddItem(Menu[] CustOrder, int menuCount){
        System.out.print("Enter the Item ID: ");
        String itemID = scanner.nextLine();
        System.out.print("Enter quantity: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        Menu orderedItem = null;
        for (int i = 0; i < menuCount; i++){
            if (CustOrder[i].getItemID().equals(itemID)){
                orderedItem = CustOrder[i];
                break;
            }
        }

        if (orderedItem != null){
            double TotalAmount = orderedItem.getItemPrice() * quantity;
            Order newOrder = new Order(orders.size() + 1, TotalAmount, quantity, orderedItem, null);
            orders.add(newOrder);
            System.out.println("Order added successfully.");
        } else {
            System.out.println("Item not found.");
        }
    }
    
     public void getRemoveItem(){
        System.out.print("Enter the Item ID to remove: ");
        String itemID = scanner.nextLine();
        boolean found = false;

        for (Order order : orders) {
        if (order.getOrderMenu().getItemID().equals(itemID)) {
            orders.remove(order);
            System.out.println("Order with Item ID '" + itemID + "' removed successfully.");
            found = true;
            break;
        }
    }

        if (!found) {
            System.out.println("Order not found.");
        }
    }

    public void getViewOrders(Menu[] CustOrder, int menuCount){
        double TotalPrice = 0.0;
        System.out.println("Current Orders:");
        if (orders.isEmpty()){
            System.out.println("No orders found.");
        } else {
            for (Order order : orders){
            String ItemName = order.getOrderMenu().getItemName();
            int quantity = order.getOrderQuantity();
            double ItemPrice = order.getOrderMenu().getItemPrice();
            double ItemTotal = quantity * ItemPrice;

            System.out.printf("Item Name: %s\n", ItemName);
            System.out.printf("Quantity: %d\n", quantity);
            System.out.printf("Total Price: RM%.2f\n\n", ItemTotal);
            TotalPrice += ItemTotal;
            }
        }
    }
    
    public void getPlaceOrder(Menu[] CustOrder, int menuCount){
        
        double TotalPrice = 0.0;
        System.out.println("\nOrder Summary:");
        System.out.println("-------------------------");

        for (Order order : orders){
            String ItemName = order.getOrderMenu().getItemName();
            int quantity = order.getOrderQuantity();
            double ItemPrice = order.getOrderMenu().getItemPrice();
            double ItemTotal = quantity * ItemPrice;

            System.out.printf("Item Name: %s\n", ItemName);
            System.out.printf("Quantity: %d\n", quantity);
            System.out.printf("Total Price: RM%.2f\n\n", ItemTotal);
            TotalPrice += ItemTotal;
        }

        System.out.println("-------------------------");
        System.out.printf("Total Amount Due: RM%.2f\n", TotalPrice);

        Payment payment = new Payment(TotalPrice, null);
        payment.getSelectPaymentMethod(); 
        payment.displayReceipt();

    }
}