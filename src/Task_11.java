public class Task_11 {
    public static void main(String[] args) {

                int[] grades = {5, 4, 3, 5, 2, 4, 5, 3};

                printGradeCounts(grades);
                printPassPercentage(grades);
                printMostCommonGrade(grades);
            }


            public static void printGradeCounts(int[] grades) {
                int[] gradeCounts = new int[6];
                for (int grade : grades) {
                    gradeCounts[grade]++;
                }

                System.out.println("Количество студентов, получивших каждую оценку:");
                for (int grade = 2; grade <= 5; grade++) {
                    System.out.println("Оценка " + grade + ": " + gradeCounts[grade]);
                }
            }

            
            public static void printPassPercentage(int[] grades) {
                int totalStudents = grades.length;
                int passedStudents = 0;

                for (int grade : grades) {
                    if (grade >= 3) {
                        passedStudents++;
                    }
                }

                double passPercentage = (double) passedStudents / totalStudents * 100;
                System.out.printf("Процент студентов, сдавших экзамен: %.2f%%%n", passPercentage);
            }

            // Метод для нахождения самой распространенной оценки
            public static void printMostCommonGrade(int[] grades) {
                int[] gradeCounts = new int[6]; // Массив для подсчета оценок
                for (int grade : grades) {
                    gradeCounts[grade]++;
                }

                int mostCommonGrade = -1;
                int maxCount = 0;

                for (int grade = 2; grade <= 5; grade++) {
                    if (gradeCounts[grade] > maxCount) {
                        maxCount = gradeCounts[grade];
                        mostCommonGrade = grade;
                    }
                }

                System.out.println("Самая распространенная оценка: " + mostCommonGrade);
            }
        }



