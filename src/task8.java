package task;

public class task8 {
   public static void main(String[] args) {
       System.out.println(sum(1234));
       System.out.println(WhileSum(739));

    }
    public static int sum(int number){
       number =Math.abs(number);
       int sum =0;
       for (; number>0; number=number/10){
          int lastDigit = number % 10;
          sum += lastDigit;
       }return sum;
    }
    public  static int WhileSum(int number){
        number =Math.abs(number);
        int sum =0;
        while (number>0){
            int lastDigit = number % 10;
            sum += lastDigit;
            number=number/10;
        }return sum;
    }
}
