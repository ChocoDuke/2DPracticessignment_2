public class Task8 {
    public static void main(String[] args) {
        double[] temps = {18, 20, 22, 19, 21, 24, 16};
        double sum = 0;
        for (int i = 0; i < temps.length; i++) {
            sum += temps[i];
        }
        double average = sum / temps.length;
        int aboveCount = 0;
        for (int i = 0; i < temps.length; i++) {
            if (temps[i] > average) {
                aboveCount++;
            }
        }
        System.out.println("Average: " + average + "; above: " + aboveCount);
    }
}
