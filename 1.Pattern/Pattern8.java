public class Pattern8 {
    public static void main(String[] args) {
        int z = 1;
        for (int i = 1; i <= 5; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(z + " ");
                z++;
            }
            System.out.println();
        }
    }
}
