public class Largest {
    static int largest (int a, int b) {
        if(a>b) {
            System.out.println("1st largest number = " + a);
        } else {
            System.out.println("2st largest number = " + b);
        }
        return 0;
    }

    static void largest(int a, int b, int c) {
        if ((a>b)&&(a>c)) {
            System.out.println(" largest number" + a);
        } else if (b>c) {
            System.out.println("largest number"+ b);
        } else {
            System.out.println("largest number"+ c);
        }
    }

    static int largest(int a, int b, int c, int d) {
        System.out.print((a>b && a>c)?a:(b>c)?b:c);

        return 0;
    }
    public static void main(String[] args) {
        largest(5,3);
        largest(6,8,9);
        largest(6,10,9, 10);
    }
}
