public class Swap {
    public static void main(String[] args){
        int a = 10, b = 20, c;

        c = a;
        a = b;
        b = c;

        System.out.println("After Swapping Numbers");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
