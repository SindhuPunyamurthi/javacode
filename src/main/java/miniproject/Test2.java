package miniproject;

public class Test2 {
    public static void main(String[] args) {
        int x = 5, y = 10;

        int exp1 = (y * (x / y + x / y));
        int exp2 = (y * x /  y + y * x / y);

        System.out.println(exp1);
        System.out.println(exp2);
    }
}
