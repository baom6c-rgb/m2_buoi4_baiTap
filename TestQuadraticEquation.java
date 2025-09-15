import java.util.Scanner;

public class TestQuadraticEquation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap a: ");
        double a = sc.nextDouble();
        System.out.println("Nhap b: ");
        double b = sc.nextDouble();
        System.out.println("Nhap c: ");
        double c = sc.nextDouble();

        QuadraticEquation equation = new QuadraticEquation(a, b, c);
        double delta = equation.getDelta();

        if (delta > 0) {
            System.out.println("Phuong trinh co 2 nghiem: ");
            System.out.println("r1 = " + equation.getRoot1());
            System.out.println("r2 = " + equation.getRoot2());
        }else if (delta == 0) {
            System.out.println("phuong trinh co nghiem kep");
            System.out.println("r = " + equation.getRoot1());
        } else {
            System.out.println("phuong trinh vo nghiem");
        }
    }
}
