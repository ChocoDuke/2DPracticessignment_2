public class Task2 {
    public static void main(String[] args) {
        int[] b = {3, -2, 0, 7, -4, 5, -1, 9, 6, -99} ;
        int sum = 0;
        for(int i = 0; i < b.length; i++) {
            if(b[i] > 0) {
                sum += b[i];
            }
        }
        System.out.println("Sum: " + sum);
    }
}
