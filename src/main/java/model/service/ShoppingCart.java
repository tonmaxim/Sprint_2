package model.service;
//коммент чтобы были изменения в файле для коммита
import model.Food;
import model.Discountable;

public class ShoppingCart {
    private Food[] foods;

    public ShoppingCart(Food[] foods) {
        this.foods = foods;
    }

    public double getTotalPriceWithoutDiscount() {
        double total = 0;
        for (int i = 0; i < foods.length; i++) {
            total = total + foods[i].getTotalPrice();
        }
        return total;
    }

   public double getTotalPriceWithDiscount() {
        double total = 0;
        for (int i = 0; i < foods.length; i ++) {
            double foodsPrice = foods[i].getTotalPrice();
            if (foods[i] instanceof Discountable) {
                double discount = ((Discountable) foods[i]).getDiscount();
                foodsPrice = foodsPrice - (foodsPrice * discount / 100);
            }
            total = total + foodsPrice;
        }
        return total;
    }

    public double getTotalVegetariansPriceWithoutDiscount() {
        double total = 0;
        for (int i = 0; i < foods.length; i ++) {
            double foodPrice = foods[i].getTotalPrice();
            if (foods[i].isVegetarian()) {
                total = total + foods[i].getTotalPrice();
            }
        }
        return total;
    }
}
