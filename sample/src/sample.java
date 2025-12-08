class Sample {
    static void test() {
        System.out.println("test()");
    }

    static void test(int arg1, int arg20) {
        System.out.println("test(arg1, arg20)");
    }

    static void test(double arg1, String arg21, int arg22) {
        System.out.println("test(arg1, arg21, arg22)");
    }

    public static void main(String[] args) {
        test();
        test(2, 3);
        test(2, "d", 3);
    }

}