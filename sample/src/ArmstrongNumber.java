public class ArmstrongNumber {

    public static void check(int a){
        int temp = a;
        int sum = 0;


        while (a>0) {
            int rem = a%10;
            sum = sum + rem*rem*rem;
            a= a/10;
        }

        if(sum == temp) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("not Armstrong Number");
        }

    }

    public static void main(String[] args) {
        check(153);

    }
}
