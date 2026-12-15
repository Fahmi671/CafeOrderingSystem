/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CafeOrderingSystem;


public class Drink extends Menu {
    private String Type;
    
    public Drink(Double ItemPrice, String Type, String ItemID, String ItemName){
        super(ItemID, ItemName, ItemPrice);
        this.Type = Type;
    }

    public String getType() {
        return Type;
    }

    public void setType(String Type) {
        this.Type = Type;
    }
    
    @Override
    public void getDisplayMenuItem(){
        System.out.println("Item ID: " + getItemID());
        System.out.println("Item Name: " + getItemName());
        System.out.printf("Price: RM%.2f%n" , getItemPrice());
        System.out.println("Type: " + Type);
    }
}

