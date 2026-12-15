/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CafeOrderingSystem;


public class Order {
    private int OrderID;
    private double TotalAmount;
    private int OrderQuantity;
    private Menu OrderMenu;
    private Payment OrderPayment;
    
    public Order(int OrderID, double TotalAmount, int OrderQuantity, Menu OrderMenu, Payment OrderPayment){
        this.OrderID = OrderID;
        this.TotalAmount = 0;
        this.OrderQuantity = OrderQuantity;
        this.OrderMenu = OrderMenu;
        this.OrderPayment = OrderPayment;
    }



    public int getOrderID() {
        return OrderID;
    }

    public void setOrderID(int OrderID) {
        this.OrderID = OrderID;
    }

    public Double getTotalAmount() {
        return TotalAmount;
    }

    public void setTotalAmount(double TotalAmount) {
        this.TotalAmount = TotalAmount;
    }

    public int getOrderQuantity() {
        return OrderQuantity;
    }

    public void setOrderQuantity(int OrderQuantity) {
        this.OrderQuantity = OrderQuantity;
    }
    
    public Menu getOrderMenu() {
        return OrderMenu;
    }

    public void setOrderMenu(Menu OrderMenu) {
        this.OrderMenu = OrderMenu;
    }
    
    public Payment getOrderPayment() {
        return OrderPayment;
    }

    public void setOrderPayment(Payment OrderPayment) {
        this.OrderPayment = OrderPayment;
    }
    
    public void getDisplayOrderDetails() {
        System.out.println("Order Details:");
        System.out.println("Item ID: " + OrderID);
        System.out.println("Quantity: " + OrderQuantity);
        System.out.println("Total: RM" + TotalAmount);
    }
    
   
}

