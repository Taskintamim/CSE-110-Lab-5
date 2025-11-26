class OuterLocal {
    void show() {
        class LocalMessage {
            void display() {
                System.out.println("This is a local inner class.");
            }
        }
        LocalMessage lm = new LocalMessage();
        lm.display();
    }
}
public class labExercise3 {
    public static void main(String[] args) {
        OuterLocal ol = new OuterLocal();
        ol.show();
    }
}