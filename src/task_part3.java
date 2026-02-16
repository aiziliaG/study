//Задан массив целых чисел: [1, 2, 3, 4, 5, 6, 7, 8, 9,10] необходимо написать программу, которая выведет в консоль все чётные числа.

public class task_part3 {
    public static void main(String[] args) {
        int[] a = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        for (int item : a) {
            if (item % 2 == 0) {
                System.out.println(item);
            }
        }
    }
}
