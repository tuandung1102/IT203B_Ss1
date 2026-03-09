import java.util.Scanner;

public class B1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Nhap nam sinh: ");
            String input = sc.nextLine();
            int year = Integer.parseInt(input);

            int age = 2026 - year;
            System.out.println("Tuoi cua ban: " + age);

        } catch (NumberFormatException e) {
            System.out.println("Loi: Vui long nhap nam sinh bang so.");
        } finally {
            sc.close();
            System.out.println("Thuc hien don dep tai nguyen trong finally...");
        }
    }
}