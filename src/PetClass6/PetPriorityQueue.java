package PetClass6;

import java.util.PriorityQueue;
import java.util.Comparator;

class PetEmergency{
    String petName;
    int priorityLevel;

    public PetEmergency(String petName, int priorityLevel){
        this.petName = petName;
        this.priorityLevel = priorityLevel;
    }
}

public class PetPriorityQueue{
    private PriorityQueue<PetEmergency> emergencyQueue = new PriorityQueue<>(Comparator.comparingInt(p -> p.priorityLevel));

    public void addEmergency(String petName, int priorityLevel){
        emergencyQueue.add(new PetEmergency(petName, priorityLevel));
        System.out.println("Emergency Added: " + petName + " (Priority: " + priorityLevel + ")");
    }

    public void processNextEmergency(){
        if (!emergencyQueue.isEmpty()){
            PetEmergency next = emergencyQueue.poll();
            System.out.println("Processing Critical Pet Emergency: " + next.petName);
        }else{
            System.out.println("No emergency cases in queue.");
        }
    }
}