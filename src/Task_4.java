import java.util.Scanner;

public class Task_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double price;

        System.out.println("Введите стоимость товара (сумма должна быть больше 100):");


        while (true) {
            System.out.print("Стоимость товара: ");
            price = scanner.nextDouble();

            if (price > 100) {
                break;
            } else {
                System.out.println("Сумма должна быть больше 100. Попробуйте снова.");
            }
        }

        System.out.println("Стоимость товара: " + price);
        scanner.close();
    }
}


