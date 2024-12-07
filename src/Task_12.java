import java.util.Arrays;
public class Task_12 {
    public static void main(String[] args) {
        
                String[] emailList = {"user1@example.com", "spam@spam.com", "user2@example.com", "junk@mail.com"};

                System.out.println("Original list: " + Arrays.toString(emailList));


                String[] filteredList = filterSpamEmails(emailList);


                printEmails(filteredList);
            }


            public static String[] filterSpamEmails(String[] emails) {

                int count = 0;
                for (String email : emails) {
                    if (!email.contains("spam")) {
                        count++;
                    }
                }


                String[] result = new String[count];
                int index = 0;
                for (String email : emails) {
                    if (!email.contains("spam")) {
                        result[index++] = email;
                    }
                }

                return result;
            }


            public static void printEmails(String[] emails) {
                System.out.println("Filtered list: " + Arrays.toString(emails));
            }
        }