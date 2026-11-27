public class Task5 {
    public static void main(String[] args) {
        int[] d = {1, 4, -2, 0, 8, 3};
        for (int i = 0; i < d.length; i++) {
            d[i] += 5;
        }
        for (int i = 0; i < d.length; i++) {
            System.out.print(d[i] + " ");
        }
    }
}