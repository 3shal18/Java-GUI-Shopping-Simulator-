/* Name: Eshal Subhani
   Course: CNT 4714 – Fall 2025
   Assignment title: Project 1 – An Event-driven Enterprise Simulation
   Date: Sunday September 7, 2025
*/

public class itemInventory {
    String itemID;
    String name;
    boolean inStock;
    int quantity;
    double price;
    double discount;
    double totalPrice;
    int cartQuantity;
    
    // Take in entire string 
    public itemInventory(String inventoryLine, int cartQuantity){
        String[] array = inventoryLine.split(", ");
        this.itemID = array[0];
        this.name = array[1];
        this.inStock = Boolean.parseBoolean(array[2]);
        this.quantity = Integer.parseInt(array[3]);
        this.price = Double.parseDouble(array[4]);
        this.cartQuantity = cartQuantity;
        
        if(cartQuantity >= 5 && cartQuantity <= 9){
            discount = 0.1;
        }
        if(cartQuantity >= 10 && cartQuantity <= 14){
            discount = 0.15;
        }
        if(cartQuantity >= 15){
            discount = 0.2;
        }
        totalPrice = (price * cartQuantity) - (price * cartQuantity * discount);
    }

    public boolean isInStock() {
        return inStock;
    }

    public String getItemID() {
        return itemID;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscount() {
        return discount;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public int getCartQuantity() {
        return cartQuantity;
    }

    public int getQuantity() {
        return quantity;
    }
}

        

