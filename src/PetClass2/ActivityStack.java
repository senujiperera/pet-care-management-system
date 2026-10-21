package PetClass2;
import java.util.Stack;

    public class ActivityStack{
        private Stack<String> stack = new Stack<>();

        public void pushActivity(String activity){
            stack.push(activity);
            System.out.println("Activity recorded (Stack): " + activity);
        }

        public void undo() {
            if (!stack.isEmpty()){
                System.out.println("Undo successful. Reverted: " + stack.pop());
            }
        }
    }
