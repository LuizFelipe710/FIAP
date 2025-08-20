import java.util.Scanner;

public class Exercicio03_RotacaoArray {

    public static void rotacionar(int[] arr, int k) {
        int n = arr.length;
        if (n == 0) return;

        k = k % n;
        if (k == 0) return;


        int[] resultado = new int[n];


        for (int i = 0; i < k; i++) {
            resultado[i] = arr[n - k + i];
        }


        for (int i = 0; i < n - k; i++) {
            resultado[i + k] = arr[i];
        }


        for (int i = 0; i < n; i++) {
            arr[i] = resultado[i];
        }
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

        System.out.print("Digite o valor de k (quantas rotações): ");
        int k = sc.nextInt();

        rotacionar(arr, k);

        System.out.print("Array após " + k + " rotações: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
