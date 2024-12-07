import java.util.Scanner;

public class Task_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите символы по одному. Для завершения введите 'x':");

        StringBuilder collectedChars = new StringBuilder();
        int count = 0;

        while (true) {
            char input = scanner.next().charAt(0);

            if (input == 'x') {
                break;
            }

            collectedChars.append(input);
            count++;
        }

        System.out.println("Общее количество символов: " + count);
        System.out.println("Собранная строка: " + collectedChars);

        scanner.close();
    }
}


