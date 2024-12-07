import java.util.Scanner;

public class Task_7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        String[] users = new String[100];
        int userCount = 0;

        System.out.println("Введите имена новых пользователей. Для завершения введите 'стоп'.");


        for (;;) {
            System.out.print("Введите имя пользователя: ");
            String username = scanner.nextLine();

            if (username.equalsIgnoreCase("стоп")) {
                break;
            }

            if (userCount < users.length) {
                users[userCount] = username;
                userCount++;
            } else {
                System.out.println("Массив заполнен, больше пользователей добавить нельзя.");
                break;
            }
        }

        System.out.println("\nСписок зарегистрированных пользователей:");
        for (int i = 0; i < userCount; i++) {
            System.out.println(users[i]);
        }

        scanner.close();
    }
}


