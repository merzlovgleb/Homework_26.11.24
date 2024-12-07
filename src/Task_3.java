import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;


public class Task_3 {
    public static void main(String[] args) {
        /*
        Разработайте программу, которая непрерывно считывает команды с клавиатуры и выполняет соответствующие действия:
	•	"привет": выводит на экран "Привет, пользователь!".
	•	"время": выводит текущие дату и время.
	•	"помощь": выводит список доступных команд.
	•	"выход": завершает программу.
Программа должна работать в цикле, пока пользователь не введет команду "выход".
         */

        Scanner sc = new Scanner(System.in);
        String command;

//        System.out.println("выход есть".length());
//        System.out.println("  выход есть  ".trim().length());
        do {
            command = sc.nextLine().toLowerCase().trim();

            /*if (command.equals("привет")) {
                System.out.println("Привет, пользователь!");
            } else if (command.equals("время")) {
                LocalDate localDate = LocalDate.now();
                LocalDateTime localDateTime = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

                System.out.println(localDate);
                System.out.println(localDateTime.format(formatter));
            } else if (command.equals("помощь")) {
                System.out.println("""
                        Всем привет! Это помогатор!
                        Команды:
                        1) Привет - выводит привет
                        2) Время - узнать текущее время
                        3) Выход - выйти
                        """);
                System.out.println("Всем привет! Это помогатор!\n" +
                        "Команды:\n" +
                        "1) Привет - выводит привет\n"+
                        "2) Время - узнать текущее время\n"+
                        "3) Выход - выйти"
                );
            }*/

            switch (command) {
                case "привет" -> {
                    System.out.println("Привет, пользователь!");
                }
                case "время" -> {
                    LocalDate localDate = LocalDate.now();
                    LocalDateTime localDateTime = LocalDateTime.now();
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

                    System.out.println(localDate);
                    System.out.println(localDateTime.format(formatter));
                }
                case "помощь" -> {
                    System.out.println("""
                        Всем привет! Это помогатор!
                        Команды:
                        1) Привет - выводит привет
                        2) Время - узнать текущее время
                        3) Выход - выйти
                        """);
                }
                default -> {
                    System.out.println("такой команды нет");
                }
            }

            /*switch (command) {
                case "привет": {
                    System.out.println("Привет, пользователь!");
                    break;
                }
                case "время": {
                    LocalDate localDate = LocalDate.now();
                    LocalDateTime localDateTime = LocalDateTime.now();
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

                    System.out.println(localDate);
                    System.out.println(localDateTime.format(formatter));
                    break;
                }
                case "помощь": {
                    System.out.println("""
                        Всем привет! Это помогатор!
                        Команды:
                        1) Привет - выводит привет
                        2) Время - узнать текущее время
                        3) Выход - выйти
                        """);
                    break;
                }
                default: {
                    System.out.println("такой команды нет");
                    break;
                }
            }*/
        } while (!command.equals("выход")); // " ВыХоД  " -> "выход"
    }
}
