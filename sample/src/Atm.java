public class Atm {
    static double withdrawl(double amt, int pin) {
     System.out.println("*******************");
     if(pin == 1234) {
         double accbal = 3000.00;
         if (amt<accbal && amt>0) {
             System.out.println("your amt has be Succesfully withdrawl = " + amt);
             accbal = accbal-amt;
             System.out.println("your amt has be account balance = " + accbal);
         } else {
             System.out.println("insufficient balance");
         }

     }  else {
         System.out.println("invalid pin");
     }

     return 0;

    }

    public static void main(String[] args) {
        withdrawl(200, 1234);
    }
}
