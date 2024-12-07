import java.util.Scanner;

public class Task_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int maxSize = 100;
        String[] words = new String[maxSize];
        int count = 0;

        System.out.println("Введите слова (введите повторное слово для завершения):");

        while (true) {
            String input = scanner.nextLine();


            boolean Duplicate = false;
            for (int i = 0; i < count; i++) {
                if (words[i].equalsIgnoreCase(input)) {
                    Duplicate = true;
                    break;
                }
            }

            if (Duplicate) {
                break;
            }

            if (count < maxSize) {
                words[count] = input;
                count++;
            } else {
                System.out.println("Достигнуто максимальное количество уникальных слов.");
                break;
            }
        }

        System.out.println("Общее количество уникальных слов: " + count);
        scanner.close();
    }
}

