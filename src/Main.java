import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int maxSize = 100;
        String[] lines = new String[maxSize];
        int count = 0;

        System.out.println("Введите строки (введите 'стоп' для завершения):");
        while (true) {
            String input = scanner.nextLine();

            if ("стоп".equalsIgnoreCase(input)) {
                break;
            }

            if (count < maxSize) {
                lines[count] = input;
                count++;
            } else {
                System.out.println("Достигнуто максимальное количество строк.");
                break;
            }
        }

        System.out.println("Введенные строки в обратном порядке:");
        for (int i = count - 1; i >= 0; i--) {
            System.out.println(lines[i]);
        }
    }
}


