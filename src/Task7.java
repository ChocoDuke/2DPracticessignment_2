public class Task7 {
    public static void main(String[] args) {
        int[] source = {3, 8, 5, 2, 7, 4, 9, 6};
        int[] evens = new int[source.length];
        int count = 0;
        for (int i = 0; i < source.length; i++) {
            if (source[i] % 2 == 0) {
                evens[count] = source[i];
                count++;
            }
        }
        for (int i = 0; i < count; i++) {
            System.out.print(evens[i] + " ");
        }
    }
}
