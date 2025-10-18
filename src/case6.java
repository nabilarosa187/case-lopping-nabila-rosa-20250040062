public class case6 {
    public static void main(String[] args) {
        int a = 0;
        int b = 0;
        int c = 1;
        System.err.print(a +" "+ b +" "+ c + " ");
        for (int i = 4; i<=10; i++) {
            int next = a + b + c;
            System.out.print( next + " ");
            a = b;
            b = c;
            c = next;
        }
        System.out.println();
    }
}
