package array;

import java.util.Scanner;

public class SingleDimensionDemo {
    /*
     * Khai báo mảng số nguyên 1 chiều gồm n phần tử (n nhập từ bàn phím)
     * ************MENU****************
     * 1. Nhập giá trị các phần tử của mảng
     * 2. Tính tổng các phần tử
     * 3. In ra các phần tử có giá trị lẻ
     * 4. In ra số lượng các phần tử chia hết cho 3
     * 5. Thoát
     * */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào số phần tử của mảng:");
        int size = Integer.parseInt(scanner.nextLine());
        int[] numbers = new int[size];
        do {
            System.out.println("***********MENU*****************");
            System.out.println("1. Nhập giá trị các phần tử");
            System.out.println("2. Tính tổng các phần tử");
            System.out.println("3. In ra các phần tử lẻ");
            System.out.println("4. Số lượng các phần tử chia hết cho 3");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    for (int i = 0; i < numbers.length; i++) {
                        System.out.printf("numbers[%d] = ", i);
                        numbers[i] = Integer.parseInt(scanner.nextLine());
                    }
                    break;
                case 2:
                    int sumNumbers = 0;
                    for (int i = 0; i < numbers.length; i++) {
                        sumNumbers += numbers[i];
                    }
                    System.out.println("Tổng các phần tử của mảng là: " + sumNumbers);
                    break;
                case 3:
                    System.out.println("Các phần tử lẻ trong mảng là:");
                    for (int i = 0; i < numbers.length; i++) {
                        if (numbers[i] % 2 != 0) {
                            System.out.printf("%d\t", numbers[i]);
                        }
                    }
                    System.out.println();
                    break;
                case 4:
                    int cntNumbers = 0;
                    for (int i = 0; i < numbers.length; i++) {
                        if (numbers[i] % 3 == 0) {
                            cntNumbers++;
                        }
                    }
                    System.out.printf("Có %d phần tử chia hết cho 3\n", cntNumbers);
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng chọn từ 1-5");
            }
        } while (true);
    }
}
