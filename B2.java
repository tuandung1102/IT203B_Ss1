import java.util.Scanner;

public class B2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Nhap tong so nguoi: ");
            int tong = sc.nextInt();

            System.out.print("Nhap so nhom: ");
            int nhom = sc.nextInt();

            int ketQua = tong / nhom;
            System.out.println("Moi nhom co: " + ketQua + " nguoi");

        } catch (ArithmeticException e) {
            System.out.println("Khong the chia cho 0!");
        }

        System.out.println("Chuong trinh van tiep tuc chay...");
        sc.close();
    }
}