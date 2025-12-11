package ObjectOritentedPrograms;

class D {
    
}
public class GarbageCollector {
    public static void main(String[] args) {
        D a1 = new D();
        a1 = new D();
        a1 = new D();
        D a2 = new D();
        a1 = null;
        System.gc();
    }
}
