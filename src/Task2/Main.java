package Task2;

public class Main {
    public static void main(String[] args) {
        Cafe cafes = new Cafe();
        cafes.loadMenuData();
        for (String coffeeMenu : cafes.getCoffeeMenu()) {
            System.out.println(coffeeMenu);
        }
    }
}
