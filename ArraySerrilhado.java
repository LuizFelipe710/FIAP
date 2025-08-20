import java.util.Scanner;


public class ArraySerrilhado {

    public static boolean ehSerrilhado (int[] arr) {
        int n = arr.length;

        if (n == 1) return true;

        Boolean menor = null;

        for (int i = 0; i < n - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                return false;
            }

            if (menor == null) {
                menor = arr[i] < arr[i + 1];
            } else {
                if (menor && arr[i] >= arr[i + 1]) return false;
                if (!menor && arr[i] <= arr[i + 1]) return false;

                menor = !menor;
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


        if (ehSerrilhado(arr)) {
            System.out.println("O array é serrilhado.");
        } else {
            System.out.println("O array não é serrilhado.");
        }

        sc.close();
    }
}


