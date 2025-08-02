public class Pattern10 {
    public static void main(String[] args) {
        int n = 4;
        //First Way
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n * 2; j++) {
                if (j <= n && j <= i) {
                    System.out.print("* ");
                } else if (j <= n && j > i) {
                    System.out.print("  ");
                } else if (j >= (n - i)) {
                    if (j <= (n * 2 - i)) {
                        System.out.print("  ");
                    } else {
                        System.out.print("* ");
                    }
                }
            }
            System.out.println();
        }
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n * 2; j++) {
                if (j <= n) {
                    if (j <= i) {
                        System.out.print("* ");
                    } else if (j > i) {
                        System.out.print("  ");
                    }
                } else if(j>(n-i)){
                    if (j <= (n*2-i)) {
                        System.out.print("  ");
                    } else {
                        System.out.print("* ");
                    }
                }
            }
            System.out.println();
        }
        //Second Way
        // int s,f = n*2-2;
        // s=0;
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<=i;j++){
        //         System.out.print("*");
        //     }
        //     for(int j=f;j>0;j--){
        //         System.out.print(" ");
        //     }
        //     for(int j=0;j<=i;j++){
        //         System.out.print("*");
        //     }
        //     f-=2;
        //     System.out.println();
        // }
        // for(int i=n;i>0;i--){
        //     for(int j=i;j>0;j--){
        //         System.out.print("*");
        //     }
        //     for(int j=s;j>0;j--){
        //         System.out.print(" ");
        //     }
        //     for(int j=i;j>0;j--){
        //         System.out.print("*");
        //     }
        //     s+=2;
        //     System.out.println();
    }
}
