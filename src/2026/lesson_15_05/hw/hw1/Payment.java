
import java.util.LinkedList;

public class Payment{

    private FoodItem[] fi = new FoodItem[100];
    private int fiCount;
    private static double foodTax = 0.2;
    private DrinkItem[] di = new DrinkItem[100];
    private int diCount;
    private static double drinkTax = 0.1;

    public Payment()
    {
        fiCount = 0;
        diCount = 0;
    }

    
    public FoodItem getFi(int x){ 
        return fi[x]; 
    }

    public int getFiCount(){
        return fiCount; 
    }

    public static double getFoodTax(){
        return foodTax; 
    }

    public DrinkItem getDi(int x){ 
        return di[x]; 
    }

    public int getDiCount(){
        return diCount; 
    }

    public static double getDrinkTax(){ 
        return drinkTax; 
    }

    public void setFi(int x, FoodItem f){ 
        fi[x] = f;
    }

    public void setFiCount(int x) {
        fiCount = x; 
    }

    public static void setFoodTax(double t){ 
        foodTax = t; 
    }

    public void setDi(int x, DrinkItem d) { 
        di[x] = d;
    }

    public void setDiCount(int x){ 
        diCount = x; 
    }

    public static void setDrinkTax(double t){
        drinkTax = t; 
    }

    // addFoodItem() – this method adds a new FoodItem object
    // addDrinkItem() – this method adds a new DrinkItem object

    // 15 e)
    public void addFoodItem(FoodItem x){
        fi[fiCount] = x;
        fiCount++;
    }

    public void addDrinkItem(DrinkItem x){
        di[diCount] = x;
        diCount++;
    }

    //16. c)
    public static double findPrice(Item[] pl, String c){
        for(int i = 0; i < pl.length; ++i){
            if(pl[i].getCode().equals(c)){
                return pl[i].getPrice();
            }
        }
        return -1;
    }

    //16. d)
    public double calculateBill(Item[] pl){
        double x = 0;

        for(int i = 0; i < fiCount; ++i){
            x += fi[i].getQuantity() * findPrice(pl,fi[i].getItemCode()) * (1 + foodTax); 
        }
        return x;
    }

    //18. b)
    public void changePrice(LinkedList<Item> pll, String c, double newPrice){
        int i = 0;

        while(i < pll.size()){
            if(pll.get(i).getCode().equals(c)){
                pll.get(i).setPrice(newPrice);
                return;
            }
            i++;
        }
    }

}
