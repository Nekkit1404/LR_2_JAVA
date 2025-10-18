// Класс Controls демонстрирует использование циклов for и while в Java
import java.util.Scanner;

public class Controls {
    public static void main(String[] args) {

        // 1. Цикл for — вывод чисел от 1 до 10 и вычисление их суммы
        int sum = 0;                                        // переменная для хранения суммы
        for (int i = 1; i <= 10; i++) {                     // цикл от 1 до 10 включительно
            System.out.println("Число: " + i);              // вывод текущего числа
            sum += i;                                       // добавляем его к сумме
        }
        System.out.println("Сумма чисел от 1 до 10: " + sum); // итоговая сумма

        // 2. Цикл while — ввод строк от пользователя до слова "exit"
        Scanner scanner = new Scanner(System.in);           // создаём объект для чтения строк
        int count = 0;                                      // счётчик введённых строк
        String input;                                       // переменная для хранения ввода

        System.out.println("\nВведите строку (для выхода введите 'exit'):");
        while (true) {                                      // бесконечный цикл
            input = scanner.nextLine();                     // читаем строку
            if (input.equalsIgnoreCase("exit")) {           // если введено "exit" (без учёта регистра)
                break;                                      // выходим из цикла
            }
            count++;                                        // увеличиваем счётчик строк
        }

        System.out.println("Количество введённых строк (без 'exit'): " + count);
        scanner.close();                                    // закрываем Scanner
    }
}
