package ObjectOritentedPrograms;
class Section1 {
    int x = 9;

}

class Section2 extends Section1 {
    int y = 50;
}

public class ReferenceCasting {
    public static void main(String[] args) {
      Section1 s1 = (Section1) new Section2();
      System.out.println(s1.x);

    }
}
