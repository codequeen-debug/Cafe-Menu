public class Order {
    //add private fields to prevent outside edits
    private MenuItem item1;
    private MenuItem item2;
    private MenuItem item3;
    private double totalAmount;

    //add public methods to protect private attributes
    public void addItem1(MenuItem item){
        this.item1 = item;
    }

    public void addItem2(MenuItem item){
        this.item2 = item;
    }

    public void addItem3(MenuItem item){
        this.item3 = item;
    }

    public void calculateTotal() {
        totalAmount = 0; //reset total to ensure no compounding across orders
        if (item1 != null) totalAmount += item1.getPrice();//ensure no one item is null before attempting addition
        if (item2 != null) totalAmount += item2.getPrice();
        if (item3 != null) totalAmount += item3.getPrice();
    }

    //display order details by calling on the displayInfo method in MenuItems
    public void displayOrderDetails() {
        System.out.println("\n~Order Details~");
        if (item1 != null) item1.displayInfo();
        if (item2 != null) item2.displayInfo();
        if (item3 != null) item3.displayInfo();
        System.out.printf("Total: $%.2f%n", totalAmount);
    }
}
