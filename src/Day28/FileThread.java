package Day28;

public class FileThread extends Thread {

    @Override
    public void run() {
        System.out.println("File operation running in: " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        new FileThread().start();
    }
}

