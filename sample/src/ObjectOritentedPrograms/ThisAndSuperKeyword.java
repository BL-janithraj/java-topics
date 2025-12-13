package ObjectOritentedPrograms;

class AA {
    int x = 20;
}

class CC extends AA {

    int x = 60;

    void display () {
        int x = 5;
        System.out.println(x);
        System.out.println(this.x);
        System.out.println(super.x);


    }
}

public class ThisAndSuperKeyword {
    public static void main(String[] args) {
        CC c1 = new CC();
        c1.display();
    }

}
