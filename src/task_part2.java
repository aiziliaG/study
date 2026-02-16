//Написать программу, которая принимает на вход две строки (a и b) и сравнивает их.
// В результате сравнения в консоль должно быть выведено одно из сообщений: "Строки неидентичны" или "Строки идентичны"

import java.util.Scanner;

public class task_part2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите 2 текстовых данных");
        String a = sc.nextLine();
        String b = sc.nextLine();

        if (a.equals(b)) System.out.println("Строки идентичны");
        else System.out.println("Строки неидентичны");
    }
}