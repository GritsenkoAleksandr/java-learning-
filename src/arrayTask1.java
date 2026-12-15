package array;

public class arrayTask1 {
    public static void main(String[] args) {
        int[] testArray = { 5, 12, 8, 45, 3};
        System.out.println(findMax(testArray));
    }
    public static int findMax(int[] numbers) {
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }return max;
    }
}
