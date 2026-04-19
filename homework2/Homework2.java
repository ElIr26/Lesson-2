package lesson_2.homework2;

public class Homework2 {
    public static void main(String[] args) {

        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("iPhone XR", "10.10.2020", "Apple", "USA", 5000, false);
        productsArray[2] = new Product("Nokia 3310", "01.01.2025", "Nokia", "Finland", 2000, false);
        productsArray[3] = new Product("Xiaomi 23", "12.12.2024", "Xiaomi", "China", 5000, true);
        productsArray[4] = new Product("Яндекс Про", "10,10,2025", "Яндекс", "Россия", 2000, true);
    }
}
