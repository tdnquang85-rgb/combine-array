import java.util.Scanner;

public class CombineArray {
    public static void main(String[] args) {
        // b1 tao 2 mang
        int[] a1;
        int[] a2;
        // b2 nhap gia tri 2 mang
        System.out.println("let input the length of the first array: ");
        Scanner scanner = new Scanner(System.in);
        int lengthA1 = scanner.nextInt();
        System.out.println("let input value for first array:");
        a1 = new int[lengthA1];
        for (int i = 0; i < lengthA1; i++) {
            a1[i] = scanner.nextInt();
        }

        System.out.println("let input the length of the second array: ");
        int lengthA2 = scanner.nextInt();
        System.out.println("let input value for second array:");
        a2 = new int[lengthA2];
        for (int i = 0; i < lengthA2; i++) {
            a2[i] = scanner.nextInt();
        }

        System.out.println("display the value of array after input");
        // hien thi 2 mang sau khi nhap
        for (int item : a1)
            System.out.println(item);
        for (int item : a2)
            System.out.println(item);

        // b3 tao mang 3 co kich thuoc =kich thuoc mang 1+ kich thuoc mang 2
        int[] a3 = new int[lengthA1 + lengthA2];
        // b4 duyet mang 1 gan tung phan tu cho mang 3

        for (int i = 0; i < lengthA1; i++)
            a3[i] = a1[i];

        // b5 duyet mang 2 gan tung phan tu cho mang 3

        for (int i = lengthA1; i < lengthA1 + lengthA2; i++)
            a3[i] = a2[i - lengthA1];
        // hien thi mang sau khi noi
        System.out.println("after combine");
        for (int item : a3)
            System.out.print(item);
        scanner.close();
    }
}