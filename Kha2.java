import java.util.Scanner;
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Nhập số thứ nhất (firstNumber): ");
    int firstNumber = scanner.nextInt();
    System.out.print("Nhập số thứ hai (secondNumber): ");
    int secondNumber = scanner.nextInt();

    System.out.println("\n--- Kết quả ---");
    System.out.println("firstNumber = " + firstNumber);
    System.out.println("secondNumber = " + secondNumber);

    int tong = firstNumber + secondNumber;
    System.out.println("Tổng = " + tong);

    int hieu = firstNumber - secondNumber;
    System.out.println("Hiệu = " + hieu);

    int tich = firstNumber * secondNumber;
    System.out.println("Tích = " + tich);

    int thuong = firstNumber / secondNumber;
    System.out.println("Thương = " + thuong);

    int phanDu = firstNumber % secondNumber;
    System.out.println("Phần dư = " + phanDu);

    scanner.close();
}