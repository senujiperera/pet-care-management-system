package PetClass1;

public class LinearSearch{
        public static void searchByName(PetLinkedList list, String searchName){
            System.out.println("\n--- Linear Search Results for: " + searchName + " ---");
            PetNode current = list.head;
            int index = 0;
            boolean found = false;
            while (current != null){
                index++;
                if (current.name.equalsIgnoreCase(searchName)){
                    System.out.println("Found at Node position " + index + " -> ID: " + current.petId);
                    found = true;
                }
                current = current.next;
            }
            if (!found){
                System.out.println("Pet not found.");
            }
        }


}
