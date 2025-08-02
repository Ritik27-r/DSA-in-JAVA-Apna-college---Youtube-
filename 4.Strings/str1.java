import java.util.Scanner;
public class str1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = "Iron man";
        String sentence ="I am Iron man";
        System.out.println(a+" "+sentence);
        // String b=sc.next();//Will accept only before a space
        // System.out.println(b);
        
        // String b = sc.nextLine();
        // System.out.println(b);
        
        System.out.println(sentence.length());
        //CharAt
        for(int i =0;i<a.length();i++){
            System.out.println(a.charAt(i));
        }

        //Compare
        String name1="Tony";//These are equal
        String name2="Tony";//but in case of hello and wello wello is greater because w is greater than h
        //compareTo gives 0 of strings are equal
        //-ve if first string is smaller
        //+ve if string1 is greater
        if(name1.compareTo(name2)==0){
            System.out.println("Strings are equal.");
        }else{
            System.out.println("Strings are not equal.");
        }

        //Substring(beginning index,ending index)
        String b =sentence.substring(0,4 );
        b = a.substring(3); 
        System.out.println(b);

        sc.close();
    }
}