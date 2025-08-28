    class MenuItem{
    String name; //field attributes created
    Double price;
    String category;
     MenuItem(String name, Double price, String category) {
         this.name = name; //this. format used to differentiate initialization from class field name
         this.price = price;
         this.category = category;
     }
     //getter and setter block get attributes and set them to parameters from constructor
         public String getName() {
         return name;
     }
     public Double getPrice() {
         return price;
     }
     public String getCategory() {
         return category;
     }
     public void setName(String name) {
         this.name = name; //setters  recieve value from getter (String name)
     }
     public void setPrice(Double price) {
         this.price = price;
     }
     public void setCategory(String category) {
         this.category = category;
     }
     public void displayInfo() { //simple display of different variables with labels
         System.out.println("Name: " + name + " | Price: $" + price + " | Category: " + category);
     }


}
//preliminary main test class
/*public class   git branch -M mainMain {

    public static void main(String[] args) {
        MenuItem menuItem = new MenuItem("cheese", 100.00, "Food");
        menuItem.displayInfo();
        }
    }*/
