package Core_Java;

class Sample {

    private Sample () {
        System.out.println("this is a Singleton program");
    }

  private static Sample s1 = new Sample();

    static Sample getsam() {
        return s1;
    }
}

public class SingletonProgram {
    public static void main(String[] args) {
        Sample s2 = Sample.getsam();
    }
}
