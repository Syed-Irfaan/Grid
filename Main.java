import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = 0;

        while (true) {
            System.out.print("Enter array size (for NxN array): ");
            try {
                N = Integer.parseInt(sc.nextLine());
                if (N <= 0) {
                    System.out.println("Enter a positive integer.");
                    continue;
                }
                break;
            } catch (Exception e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }

        int[][] arr = new int[N][N];
        Random r = new Random();

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                arr[i][j] = 2 * (r.nextInt(10) + 1); 
            }
        }
        System.out.println("\nGenerated 2D array:\n");
        printHeader(N);
        printGrid(arr, N, -1); 

        int X = 0;
        while (true) {
            System.out.print("\nEnter a number to highlight (even number 2–20): ");
            try {
                X = Integer.parseInt(sc.nextLine());
                if (X >= 2 && X <= 20 && X % 2 == 0)
                    break;

            } catch (Exception e) {
                System.out.println("Invalid entry. Try again.");
            }
        }

        System.out.println("\nArray with " + X + " highlighted:\n");
        printHeader(N);
        int count = printGrid(arr, N, X);

        System.out.println("\nNumber " + X + " appeared " + count + " time(s)");
    }

    public static void printHeader(int N) {
        System.out.print("    ");
        for (int i = 0; i < N; i++)
            System.out.printf("%02d  ", i);
        System.out.println();

        System.out.print("    ");
        for (int i = 0; i < N; i++)
            System.out.print("+----");
        System.out.println("+");
    }

    public static int printGrid(int[][] arr, int N, int X) {
        int count = 0;

        for (int i = 0; i < N; i++) {
            System.out.printf("%02d  ", i);

            for (int j = 0; j < N; j++) {
                System.out.print("| ");

                if (arr[i][j] == X) {
                    System.out.printf("[%d] ", arr[i][j]);
                    count++;
                } else {
                    System.out.printf("%2d  ", arr[i][j]);
                }
            }

            System.out.println("|");

            System.out.print("    ");
            for (int j = 0; j < N; j++)
                System.out.print("+----");
            System.out.println("+");
        }

        return count;
    }
}
