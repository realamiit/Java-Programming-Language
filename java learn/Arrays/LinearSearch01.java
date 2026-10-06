/**
 * Linear Search
 */
public class LinearSearch01 {

    public static String Ordered_Food(String[] menue, String Order) {
        for (int i = 0; i < menue.length; i++) {
            if (menue[i].equals(Order)) {
                return menue[i];
            }
        }
        return "-1";
    }

    public static void main(String[] args) {
        String[] menue = { "Dosa", "Not-Soppy-Noobles", "Soppy Noodles", "Magee", "Pasta", "Cold Drink", "Samose",
                "Momos", "Spring Roll", "Alu peties", "Burgger" };
        String Order = "Cold Drink";

        String index = Ordered_Food(menue, Order);
        if (index == "-1") {
            System.out.println("Here's No Dish Avilable to this name! Order Somthings Else From the Option Bellow!");
        } else {
            System.out.println("Thank'U for Ordering!! You are order " + index + " it will Recived From the Counter");
        }
    }

}