import java.util.Scanner;

public class prac1 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1; i<=10; i++){
            System.out.println(n+" * "+i+" = "+(n*i));
        }
    }
}
