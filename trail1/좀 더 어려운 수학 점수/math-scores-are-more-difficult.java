import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A_M = sc.nextInt();
        int A_E = sc.nextInt();
        int B_M = sc.nextInt();
        int B_E = sc.nextInt();

        if (A_M < B_M)
            System.out.println("B");
        
        else if (A_M > B_M)
            System.out.println("A");

        else if (A_E > B_E)
            System.out.println("A");

        else 
            System.out.println("B");

        

      
        }
    }