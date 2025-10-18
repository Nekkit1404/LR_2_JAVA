// Класс Basics демонстрирует основы Java: переменные, арифметику, строки, ввод и вывод в файл
import java.util.Scanner;                  // для ввода данных с клавиатуры
import java.io.PrintWriter;                // для записи текста в файл
import java.io.FileNotFoundException;      // для обработки ошибок при записи в файл

public class Basics {
    public static void main(String[] args) {

        // 1. Объявление переменных разных типов
        int age = 19;                      // целое число — возраст
        double height = 1.88;              // дробное число — рост в метрах
        String name = "Никита";              // строка — имя пользователя
        boolean isStudent = true;          // логическое значение — студент или нет

        // Вывод значений переменных в консоль
        System.out.println("Возраст: " + age);
        System.out.println("Рост: " + height);
        System.out.println("Имя: " + name);
        System.out.println("Студент: " + isStudent);

        // 2. Арифметические операции с переменными
        int num1 = 10, num2 = 5;           // создаём две переменные типа int
        int sum = num1 + num2;              // сложение
        int diff = num1 - num2;             // вычитание
        int mult = num1 * num2;             // умножение
        double div = (double) num1 / num2;  // деление с приведением к double

        System.out.println("\nАрифметические операции:");
        System.out.println("Сумма: " + sum);
        System.out.println("Разность: " + diff);
        System.out.println("Произведение: " + mult);
        System.out.println("Деление: " + div);

        // 3. Работа со строками
        String surname = "Баглай";                         // фамилия
        String fullName = name + " " + surname;             // объединение строк (конкатенация)
        System.out.println("\nПолное имя: " + fullName);
        System.out.println("Длина строки: " + fullName.length()); // метод length() возвращает длину строки
        System.out.println("Сравнение 'Java' и 'java': " + "Java".equals("java")); // строгое сравнение
        System.out.println("Без учёта регистра: " + "Java".equalsIgnoreCase("java")); // сравнение без учёта регистра

        // 4. Ввод данных с клавиатуры и запись в файл
        Scanner scanner = new Scanner(System.in);           // создаём объект Scanner для чтения с консоли
        try (PrintWriter writer = new PrintWriter("basics_output.txt")) { // создаём writer для записи в файл

            System.out.print("\nВведите первое число: ");   // запрос числа у пользователя
            double a = scanner.nextDouble();                // чтение первого числа

            System.out.print("Введите второе число: ");     // запрос второго числа
            double b = scanner.nextDouble();                // чтение второго числа

            // выполняем арифметические операции и записываем результат в файл
            writer.println("Результат сложения: " + (a + b));
            writer.println("Результат вычитания: " + (a - b));
            writer.println("Результат умножения: " + (a * b));

            if (b != 0)
                writer.println("Результат деления: " + (a / b)); // проверка деления на ноль
            else
                writer.println("Ошибка: деление на ноль!");

            System.out.println("Результаты сохранены в basics_output.txt"); // уведомление пользователя

        } catch (FileNotFoundException e) {                 // обработка ошибок записи
            System.out.println("Ошибка при записи в файл!");
        } catch (Exception e) {                             // обработка ошибок ввода
            System.out.println("Ошибка ввода! Проверьте корректность данных.");
        }

        // 5. Побитовые операции
        int x = 109, y = 17;                                // два целых числа
        int binarySum = x + y;                              // обычное сложение
        System.out.println("\n109 + 17 в двоичной системе: " + Integer.toBinaryString(binarySum)); // преобразование в двоичный формат

        int num = 42;                                       // произвольное число
        int inverted = ~num;                                // оператор ~ — побитовое отрицание
        int cube = num * num * num;                         // возведение в третью степень
        System.out.println("Обратное число для " + num + ": " + inverted);
        System.out.println("Куб числа " + num + ": " + cube);

        scanner.close();                                    // закрываем Scanner
    }
}

