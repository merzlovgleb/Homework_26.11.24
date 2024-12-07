import java.util.Arrays;

public class Task_13_list {
    int copacity = 4;
    int size = 0;
    String[] array = new String[copacity];

    public void add(String newElement) {
        if (size + 1 == copacity) {
            resize();
        }
        array[size] = newElement;
        size += 1;
    }


    @Override
    public String toString() {
        return "Task_13_list{" +
                "copacity=" + copacity +
                "\narray=" + Arrays.toString(array) +
                '}';
    }

    public void resize() {
        String[] newArray = new String[copacity * 2];

        for (int i = 0; i < copacity; i++) {
            newArray[i] = array[i];
        }

        copacity *= 2;

        array = newArray;
    }

    public void delete(String elementToDelete) {
        for (int i = 0; i < size; i++) {
            if (array[i].equals(elementToDelete)) {
                for (int j = i; j < size; j++) {
                    array[j] = array[j + 1];
                }
                size -= 1;
                i--;
            }
        }
    }
        public void find (String elementToFind){
            for (int i = 0; i < size; i++) {
                if (array[i].equals(elementToFind)) {
                    System.out.println("Элемент найден на индексе: " + i);
                    return;

                }
            }
            System.out.println("Элемент не найден");
        }
}



