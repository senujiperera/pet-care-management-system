package PetClass1;

public class PetLinkedList{
    public PetNode head=null;

    public void addPet(String petId, String name, String species, int age){
        PetNode newNode=new PetNode(petId, name, species, age);
        if (head == null){
            head = newNode;
        } else {
            PetNode current = head;
            while (current.next != null){
                current = current.next;
            }
            current.next = newNode;
        }
        System.out.println("Pet added to Linked List: " + name);
    }

    public void displayPets(){
        System.out.println("\n--- Dynamic Pet Records (Singly Linked List) -");
        PetNode current = head;
        while (current != null){
            System.out.println("ID: " + current.petId + " | Name: " + current.name + "| Species:" + current.species + " | Age: " + current.age);
            current = current.next;
        }
    }
}