public class Cafe {
    //attributes used to create a menu board from which customers will choose
    MenuItem menuItem1;
    MenuItem menuItem2;
    MenuItem menuItem3;
    Order currentOrder;


    //methods to assign a MenuItem object each slot of cafe's menu
    void addMenuItem1(MenuItem item) {
        this.menuItem1 = item;
    }

    void addMenuItem2(MenuItem item) {
        this.menuItem2 = item;
    }

    void addMenuItem3(MenuItem item) {
        this.menuItem3 = item;
    }

    void placeOrder(Order order) {
        this.currentOrder = order;//save order
        order.calculateTotal();//call calc total from order class to compute
    }
    //display menu details by calling on the displayInfo method from MenuItems
    public void displayMenu() {
        System.out.println("~Cafe Menu~");
        if (menuItem1 != null) menuItem1.displayInfo();
        if (menuItem2 != null) menuItem2.displayInfo();
        if (menuItem3 != null) menuItem3.displayInfo();
    }
    }
class Main {
    public static void main(String[] args) {
        //create new cafe
        Cafe cafe = new Cafe();

        //create menu items
        MenuItem menuItem = new MenuItem("Cappuccino", 7.50, "Beverage");
        MenuItem menuItem1 = new MenuItem("Sandwich", 1.05, "Food");
        MenuItem menuItem2 = new MenuItem("Muffin", 0.75, "Food");

        //add to actual cafe menu for displsay
        cafe.addMenuItem1(menuItem);
        cafe.addMenuItem2(menuItem1);
        cafe.addMenuItem3(menuItem2);

        //display menu
        cafe.displayMenu();

        //create new order
        Order order = new Order();
        order.addItem1(menuItem);
        order.addItem2(menuItem1);

        //place order
        cafe.placeOrder(order);

        //display order details
        order.displayOrderDetails();

        //total price
        order.calculateTotal();
    }
}



