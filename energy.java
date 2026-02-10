import java.util.Scanner;

public class energy {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the amount of water in kilograms ");
        double weight = sc.nextDouble();

        System.out.println("enter the initial temperature");
        double t0 = sc.nextDouble();

        System.out.println("enter the final temperature ");
        double t1 = sc.nextDouble();

        double energy = (weight*(t1-t0))*4184;
        System.out.println("the energy which is required is"+energy);
        sc.close();
    }

    
}
/* */