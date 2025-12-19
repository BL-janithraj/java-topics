package Core_Java;

class MyOwnExpection extends Exception {

    MyOwnExpection() {
        System.out.println("this is my own exception throwing");
    }

    void ageNotValid() {
        System.out.println("your not allowed for the  voting");
    }

}



public class ExceptionProgram4 {
    public static void main(String[] args)  {
        int age = 14;

            voteage(age);




    }
    static void voteage (int age)  {
        if(age> 18) {
            System.out.println("your allowed for the voting");
        } else {
            try{
                throw new MyOwnExpection();
            } catch(MyOwnExpection e) {
                e.ageNotValid();
            }

        }
    }
}

