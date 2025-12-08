class Circle {

    static final double pi = 3.14;
    static double areaOfCircele(int a) {
        return pi*a;
    }

    static Double perimeterOfCircle(double a) {
        System.out.println(a*pi);
        return  0.00;
    }

    public static void main(String[] args) {
       System.out.println(areaOfCircele(8));
       perimeterOfCircle(3.5);
    }
}
