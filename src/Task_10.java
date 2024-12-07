public class Task_10 {
    public static void main(String[] args) {
        // Массив с количеством проданных товаров за каждый день недели
        int[] sales = {120, 85, 90, 100, 95, 110, 80};

        // Вызов методов для вычислений
        int totalSales = calculateTotalSales(sales);
        double averageSales = calculateAverageSales(sales);
        int maxSalesDay = findMaxSalesDay(sales);

        // Вывод результатов
        System.out.println("Общее количество проданных товаров за неделю: " + totalSales);
        System.out.println("Среднее количество продаж в день: " + averageSales);
        System.out.println("День с максимальными продажами: " + (maxSalesDay + 1)); // День недели начинается с 1
    }

    // Метод для вычисления общего количества продаж
    public static int calculateTotalSales(int[] sales) {
        int total = 0;
        for (int sale : sales) {
            total += sale;
        }
        return total;
    }

    // Метод для вычисления среднего количества продаж в день
    public static double calculateAverageSales(int[] sales) {
        int total = calculateTotalSales(sales);
        return (double) total / sales.length;
    }

    // Метод для нахождения дня с максимальными продажами
    public static int findMaxSalesDay(int[] sales) {
        int maxSales = sales[0];
        int maxSalesDay = 0;
        for (int i = 1; i < sales.length; i++) {
            if (sales[i] > maxSales) {
                maxSales = sales[i];
                maxSalesDay = i;
            }
        }
        return maxSalesDay;
    }
}