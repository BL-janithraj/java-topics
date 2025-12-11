package ObjectOritentedPrograms;

class Food {
    static final String hotelName = "Thalapakattu";
    final String foodName;
    final double foodPrice;
     int orderCount;
    final String foodType;
    Food(String foodName, double foodPrice, int orderCount, String foodType) {
        System.out.println("food is being prepared");
        this.foodName = foodName;
        this.foodPrice = foodPrice;
        this.orderCount = orderCount;
        this.foodType = foodType;
    }


    Food(String foodName, double foodPrice, String foodType) {
        System.out.println("food is being prepared");
        this.foodName = foodName;
        this.foodPrice = foodPrice;
        this.foodType = foodType;
    }

    void display() {
        System.out.println("food is being displayed");
        System.out.println("foodName = "+ foodName);
        System.out.println("foodPrice = "+ foodPrice);
        System.out.println("orderCount = "+ ( (orderCount > 0) ? orderCount : 4));
        System.out.println("foodType = "+ foodType);
    }



}

public class MainHotel {
    public static void main(String[] args) {
        Food f1 = new Food ("itly", 89.00, 3, "vegetarian");
        f1.display();
        Food f2 = new Food("itly", 89.00, "vegetarian");
        f2.display();

    }
}
