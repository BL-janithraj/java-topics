package Core_Java;

public class MultiThreadProgram extends Thread {
    private int id;
    private  String name;
    MultiThreadProgram(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public void count () {
        for(int i = 0; i<5; i++) {
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("this is a multi thread running" + (i+1)+ "times and Id value is = " + id + "and Name = "+ name);

        }
    }

    public static void main(String[] args) {
        MultiThreadProgram m1 = new MultiThreadProgram(12, "abc");
        MultiThreadProgram m2 = new MultiThreadProgram(13, "def");
        long startTime = System.currentTimeMillis();
        m1.count();
        System.out.println("************");
        m2.count();
        long endTime = System.currentTimeMillis();
        System.out.println(startTime - endTime);
    }
}
