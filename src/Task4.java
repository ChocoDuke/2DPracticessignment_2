public class Task4 {
    public static void main(String[] args) {
        int[] c = {8, 3, 5, 3, 9, 2, 6} ;
        int min = 8;
        int minIndex = 0;
        for(int i = 1; i < c.length; i++) {
            if(c[i] < min) {
                min = c[i];
                minIndex = i;
            }
        }
        System.out.println("Min: " + min + ", " + "index: " + minIndex);
    }
}
