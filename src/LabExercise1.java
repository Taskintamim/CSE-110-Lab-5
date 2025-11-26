class Greeting {
    String outerMsg = "Hello from Outer";
    class Message {
        void display() {
            System.out.println("Hello from Inner");
            System.out.println("Outer says: " + outerMsg);
        }
    }
}
public class LabExercise1 {
    public static void main(String[] args) {
        Greeting g = new Greeting();
        Greeting.Message msg = g.new Message();
        msg.display();
    }
}