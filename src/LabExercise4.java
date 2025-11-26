public class LabExercise4 {
    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) {
            final int currentValue = i;
            class CounterPrinter {
                void print() {
                    System.out.println("Loop value: " + currentValue);
                }
            }
            CounterPrinter cp = new CounterPrinter();
            cp.print();
        }
    }
}