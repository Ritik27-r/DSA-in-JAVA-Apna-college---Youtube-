import java.util.Scanner;

public class func2 {
    public static int CalSum(int a, int b) {
        int sum = a + b;
        return sum;
    }
    public static int CalPro(int a, int b){
        int pro = a*b;
        return pro;
    }
    public static int Fact(int a){
        if(a==0||a==1){
            return 1;
        }
        else if(a>1){
            return a*Fact(a-1);
        }
        else{
            System.out.println("Can't be used for negative numbers");
            return 0;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x, y;
        //SUM
        System.out.println("Enter values to add");
        x = sc.nextInt();
        y = sc.nextInt();
        int s = CalSum(x, y);
        System.out.println("The sum is " + s+".");

        //PRODUCT
        System.out.println("Enter the numbers for product");
        x=sc.nextInt();
        y=sc.nextInt();
        int p = CalPro(x, y);
        System.out.println("The product of these number is "+p+".");

        //FACTORIAL
        System.out.println("Enter a value for factorial ");
        x=sc.nextInt();
        System.out.println(Fact(x));

        sc.close();
    }
}
