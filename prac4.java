import java.util.Scanner;

public class prac4 {
    static void main() {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        if(n%2==1 || (n%2==0 && n>=6 && n<=20)){
            System.out.println("Weird");
        }
        else System.out.println("Not Weird");
    }
}
