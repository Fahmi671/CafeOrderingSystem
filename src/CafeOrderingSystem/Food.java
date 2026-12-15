/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CafeOrderingSystem;


public class Food extends Menu{
    
    private String Description;
    
    public Food(String ItemID, String ItemName, double ItemPrice, String Description){
        super(ItemID, ItemName, ItemPrice);

        this.Description = Description;
    }



    public String getDescription() {
        return Description;
    }

    public void setDescription(String Description) {
        this.Description = Description;
    }
    
    @Override
    public void getDisplayMenuItem() {
        System.out.println("Item ID: " + getItemID());
        System.out.println("Item Name: " + getItemName());
        System.out.printf("Price: RM%.2f%n" , getItemPrice());
        System.out.println("Description: " + Description);
    }
    
}

