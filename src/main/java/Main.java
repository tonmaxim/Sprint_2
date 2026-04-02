import model.Food;
import model.Meat;
import model.Apple;
import model.service.ShoppingCart;
import model.constants.Colour;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100);
        Apple redApple = new Apple(10, 50, Colour.red);
        Apple greenApple = new Apple(8, 60, Colour.green);

        Food[] foods = {meat, redApple, greenApple};

        ShoppingCart cart = new ShoppingCart(foods);

        System.out.println("Общая сумма товаров без скидки: " + cart.getTotalPriceWithoutDiscount() + "руб");
        System.out.println("Общая сумма товаров со скидкой: " + cart.getTotalPriceWithDiscount() + "руб");
        System.out.println("Общая сумма вегетарианских товаров без скидки: " + cart.getTotalVegetariansPriceWithoutDiscount() + "руб");
    }
}
