/*/1. Написать программу, которая принимает на вход два целых числа (a и b) и совершает с ними следующие действия:
- сравнивает эти два числа и возвращает результат сравнения путем вывода в консоль одного из вариантов: "a > b", "a < b" или "a = b";
- совершает с этими числами операции сложения, вычитания, деления и умножения и результат выводит в консоль.
*/

import java.util.Scanner;

public class task_part1 {


    public static void main(String[] args) {

        int sum = 0;
        int mltp = 0;
        double divby = 0;
        int diff = 0;

        Scanner sc = new Scanner(System.in);
        System.out.println("Ведите 2 числа");
        while (!sc.hasNextInt()) {
            System.out.println("Пожалуйста, введите число");
            sc.next();
        }
        int a = sc.nextInt();
        while (!sc.hasNextInt()) {
            System.out.println("Пожалуйста, введите число");
            sc.next();
        }
        int b = sc.nextInt();


        sum = a + b;
        mltp = a * b;
        diff = a > b ? a - b : b - a;

        System.out.print(
                "Результат сложения = " + sum + System.lineSeparator() +
                        "Результат вычитания = " + diff + System.lineSeparator() +
                        "Результат умножения = " + mltp+ System.lineSeparator());
        try {
            divby = a > b ?  a / b :  b / a;
            System.out.println("Результат деления = " + divby + System.lineSeparator());
        } catch (ArithmeticException e) {
            System.out.println("Выражение деления не выполнено, делить на 0 нельзя!");
        }
    }
}
