package PetClass2;
import java.util.LinkedList;
import java.util.Queue;

public class AppointmentQueue{
    private Queue<String> queue = new LinkedList<>();

    public void enqueue(String details){
        queue.add(details);
        System.out.println("Appointment added to Queue: " + details);
    }

    public void dequeue(){
        if (!queue.isEmpty()){
            System.out.println("Processing Appointment: " + queue.poll());
        }
    }
}