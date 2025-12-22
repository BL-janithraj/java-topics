package Core_Java;

class Hero extends Thread {
public void run() {
    for(int i = 0; i <= 5; i++) {
        System.out.println("this is a hero class runinng" + (i+1) +" times");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
}
public class ThreadProgram {
    public static void main(String[] args) {
        Hero h1 = new Hero();
        Hero h2 = new Hero();
        h1.start();
        h2.start();


    }

}
