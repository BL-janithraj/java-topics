package Core_Java;

class Demon implements Runnable {
  public   void run () {
        for(int i = 0; i<= 5; i++) {
            System.out.println("this is runnable inteface " + (i+1)+ "times");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}


public class ThreadProgram2 {
    public static void main(String[] args) {
        Demon d1 = new Demon();
        Demon d2 = new Demon();
        Thread t1 = new Thread(d1);
        Thread t2 = new Thread(d2);
        t1.start();
//        t2.start();
        Hero h1 = new Hero();
        h1.start();

    }
}
