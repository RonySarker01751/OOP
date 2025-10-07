public class Test {
    int max = 100;
    private static int var = 50;

    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.println(a + b);

        Test obj = new Test();
        System.out.println(obj.max);
        System.out.println(var);

        sum(obj.max, a, b);
    }

    private static void sum(int min, int d, int e) {

        // Test obj = new Test();
        System.out.println(min);
        System.out.println(var);
        System.out.println(d + e);

    }
}
