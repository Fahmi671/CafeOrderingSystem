/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CafeOrderingSystem;


public abstract class Menu {
    protected String ItemID;
    protected String ItemName;
    protected double ItemPrice;
    
    public Menu(String ItemID, String ItemName, double ItemPrice){
        this.ItemID = ItemID;
        this.ItemName = ItemName;
        this.ItemPrice = ItemPrice;
    }

    public String getItemID() {
        return ItemID;
    }

    public void setItemID(String ItemID) {
        this.ItemID = ItemID;
    }

    public String getItemName() {
        return ItemName;
    }

    public void setItemName(String ItemName) {
        this.ItemName = ItemName;
    }
    
    public double getItemPrice() {
        return ItemPrice;
    }

    public void setItemPrice(double ItemPrice) {
        this.ItemPrice = ItemPrice;
    }
    
    
    public void getDisplayMenuItem() {
        
    }
    
    
}
