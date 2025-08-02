import java.util.Scanner;

public class func3 {
    public static int Aver(int a, int b, int c) {
        int sum = a + b + c;
        int ave = sum / 3;
        return ave;
    }

    public static int SumOdd(int a) {
        int sum = 0;
        for (int i = 1; i <= a; i++) {
            if (i % 2 != 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static int Greater(int a,int b){
        if(a>b){
            return a;
        }
        else{
            return b;
        }
    }

    public static String EligibleToVote(int a){
        if(a>=18){
            return "Eligible to vote";
        }
        else{
            return "Not eligible";
        }
    }

    public static int GreatestDivisor(int a, int b){
        int div = 0,n;
        if(a<b){
            n=a;
        }
        else{
            n=b;
        }
        for(int i =1;i<=n;i++){
            if(a%i==0&&b%i==0){
                div =i;
            }
        }
        return div;
    }

    public static int fib(int a){
        if(a==0){
            return 0;
        }
        else if(a==1){
            return 1;
        }
        else{
            return fib(a-1)+fib(a-2);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Question: Average of three numbers
        System.out.println("Enter 3 numbers: ");
        int x, y, z;
        x = sc.nextInt();
        y = sc.nextInt();
        z = sc.nextInt();
        System.out.println("The average is " + Aver(x, y, z));

        // Question: Sum of odd numbers
        System.out.println("Enter limit for n");
        x = sc.nextInt();
        System.out.println("Sum of all odd numbers is " + SumOdd(x));

        // Question: Greater than
        System.out.println("Enter 2 numbers: ");
        x=sc.nextInt();
        y=sc.nextInt();
        System.out.println("The greater number is "+Greater(x,y));

        //Question: Eligible to vote
        System.out.println("Enter your age :");
        x=sc.nextInt();
        System.out.println(EligibleToVote(x));

        //Question: Greatest Common Divisor
        System.out.println("Enter two nmbers :");
        x=sc.nextInt();
        y=sc.nextInt();
        System.out.println("The Greatest Common Divisor is "+GreatestDivisor(x, y));

        //Question: Fibonacci Series
        int n;
        System.out.println("Enter the limits for fibonacci series:v");
        n=sc.nextInt();
        for(int i=0;i<=n;i++){
            System.out.print(fib(i)+" ");
        }
        sc.close();
    }
}
