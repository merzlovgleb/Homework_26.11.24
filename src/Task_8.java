public class Task_8 {
    public static void main(String[] args) {

        double[] temperatures = {20.5, 21.0, 19.5, 22.0, 21.5, 20.0, 22.5};


        double sum = 0.0;
        int count = 0;


        for (int i = 0; i < temperatures.length; ) {
            sum += temperatures[i];
            count++;
            i++;
        }


        double average = (count > 0) ? (sum / count) : 0.0;


        System.out.println("Средняя температура: " + average);
    }
}