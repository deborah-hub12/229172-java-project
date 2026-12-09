public class OOP_Group_Discussion {
    private String productName;
    private double price;
    private int quantity;

    public OOP_Group_Discussion(String productName, double price, int quantity){
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }


    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName){
        if (productName != null && !productName.trim().isEmpty()){
            this.productName = productName;
        }
    
        
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price){
        if (price > 0){
            this.price = price;
        } else {
            System.out.println("Invalid price!");
        }
    }

    public int getQuantity() {
        return quantity;
    }


    public void addStock(int amount){
        if (amount > 0){
            quantity += amount;
        } else {
            System.out.println("Invalid stock amount!");
        }
    }

    public void sellProduct(int amount){
        if (amount > 0 && amount <= quantity){
            quantity -= amount;
        } else {
            System.out.println("Invalid quantity!");
        }
    }


    public void displayProduct(){
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }
}