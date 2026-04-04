package model;

public abstract class Food implements Discountable{
    protected int amount; //количество в кг
    protected double price; //цена за кг
    protected boolean isVegetarian;

    public Food(int amount, double price, boolean isVegetarian) {
        this.amount = amount;
        this.price = price;
        this.isVegetarian = isVegetarian;
    }

    public double getTotalPrice() {
        return amount * price;
    }

    public  boolean isVegetarian() {
        return isVegetarian;
    }
}