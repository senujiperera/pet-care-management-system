package PetClass1;

public class PetNode{
    public String petId;
    public String name;
    public String species;
    public int age;
    public PetNode next;

    public PetNode(String petId, String name, String species, int age) {
        this.petId = petId;
        this.name = name;
        this.species = species;
        this.age = age;
        this.next = null;
    }
}