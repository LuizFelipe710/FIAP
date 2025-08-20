import java.util.Scanner;

public class Exercicio02_ArrayPalindromo {

    public static boolean ehPalindromo(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n / 2; i++) {
            if (arr[i] != arr[n - 1 - i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Digite a quantidade de elementos: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Digite os elementos do array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }


        if (ehPalindromo(arr)) {
            System.out.println("O array é palíndromo.");
        } else {
            System.out.println("O array não é palíndromo.");
        }

        sc.close();
    }
}
