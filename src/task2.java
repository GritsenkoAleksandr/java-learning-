package task;

/**
 * Вывести таблицу умножения для числа N от 1 до 10
 */

public class task2 {
    public static void main(String[] args) {
    mult(3);
 //       System.out.println("finish " + mult(3));
    }

    public static void mult(int value) {
 //       int result=1;
        for (int i = 1; i <= 10; i++) {
           int result = value * i;
            System.out.println(value + " x "+i+" = "+result);

        }
//        return result;
    }
}
