import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap vao chieu rong = ");
        float width = Float.parseFloat(scanner.nextLine());
        System.out.print("Nhap vao chieu cao = ");
        float heigt = Float.parseFloat(scanner.nextLine());

        float area = width * heigt;
        float perimeter = 2 * (width + heigt);

        System.out.printf("Dien tich: %.2f\n", area);
        System.out.printf("Chu vi: %.2f", perimeter);

        scanner.close();
    }
}