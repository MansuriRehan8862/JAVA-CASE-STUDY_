import java.util.Scanner;

public class Runwaylength
 {
    
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the speed of the areoplane");
        double v = sc.nextDouble();

        System.out.println("enter the accelaration of aeroplane");
        double a = sc.nextDouble();
        double length=(v*v)/2*a;
        System.out.println("the length of runway required is"+length);
        sc.close();
    }

}
