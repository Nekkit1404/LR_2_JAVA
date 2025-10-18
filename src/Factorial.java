// Класс Factorial вычисляет факториал введённого пользователем числа
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileNotFoundException;

public class Factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);           // объект для чтения числа
        System.out.print("Введите число: ");

        try {
            int n = scanner.nextInt();                      // считываем введённое число

            if (n < 0) {                                    // проверяем на отрицательность
                System.out.println("Ошибка: факториал отрицательного числа не существует.");
                return;                                     // выходим из программы
            }

            long factorial = 1;                             // переменная для хранения результата
            for (int i = 1; i <= n; i++) {                  // цикл от 1 до n
                factorial *= i;                             // умножаем на текущее значение i
            }

            // запись результата в файл
            try (PrintWriter writer = new PrintWriter("factorial.txt")) {
                writer.println("Факториал числа " + n + " равен: " + factorial);
                System.out.println("Результат сохранён в factorial.txt");
            } catch (FileNotFoundException e) {             // обработка ошибок записи
                System.out.println("Ошибка записи в файл.");
            }

        } catch (Exception e) {                             // обработка некорректного ввода
            System.out.println("Ошибка: введите корректное целое число.");
        } finally {
            scanner.close();                                // закрываем Scanner в любом случае
        }
    }
}
