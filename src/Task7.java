package task;

public class Task7 {
    static void main(String[] args) {


        System.out.println(sumEvenNumber(10));

    }
    public static int sumEvenNumber(int limit){
        limit=Math.abs(limit);
        int digit =0;
        for (int i =1;i<=limit;i++){
            if (i%2==0){
                digit=digit+i;
            }

        }return digit;
    }
}
