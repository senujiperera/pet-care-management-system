package PetClass4;
import java.util.Hashtable;

public class PetHashTable{
    private Hashtable<Integer, String> petTable = new Hashtable<>();

    public void addPet(int id, String name){
        petTable.put(id, name);
        System.out.println("Pet added to Hash Table -> ID: " + id + ", Name: " + name);
    }

    public void getPet(int id){
        String name = petTable.get(id);
        if (name != null){
            System.out.println("Found Pet via Hash Table: ID " + id + " is " + name);
        } else{
            System.out.println("Pet with ID " + id + " not found.");
        }
    }
}