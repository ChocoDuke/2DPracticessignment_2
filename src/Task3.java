import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[8];
        int count = 0;
        for(int i = 0; i < numbers.length; i++) {
            System.out.print("Please, enter 8 numbers: ");
            numbers[i] = scanner.nextInt();
            if(numbers[i] >= 10 && numbers[i] <= 20) {
                count++;
            }
        }
        System.out.println("Count: " + count);
    }
}
