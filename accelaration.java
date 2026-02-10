import java.util.Scanner;

public class accelaration {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the initial velocity");
        double v0 = sc.nextDouble();

        System.out.println("enter the final velocity");
        double v1 = sc.nextDouble();

        System.out.println("enter the amount of time span ");
        double t = sc.nextDouble();
        double accelaration = (v1-v0)/t;
        System.out.println("the average accelaration is"+accelaration);
        sc.close();
    }

}
