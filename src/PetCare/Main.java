package PetCare;

import PetClass1.CategoryArray;
import PetClass1.PetLinkedList;
import PetClass1.LinearSearch;
import PetClass2.ActivityStack;
import PetClass2.AppointmentQueue;
import PetClass2.BubbleSort;
import PetClass3.BinarySearchTree;
import PetClass3.SelectionSort;
import PetClass4.AVLTree;
import PetClass4.InsertionSort;
import PetClass5.Graph;
import PetClass5.MergeSort;
import PetClass6.HashTable;
import PetClass6.SetADT;
import PetClass6.QuickSort;

public class Main{
    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("   PET CARE MANAGEMENT SYSTEM (START)    ");
        System.out.println("=========================================\n");

        // 1 Demonstration
        CategoryArray catArray = new CategoryArray();
        catArray.displayCategories();
        PetLinkedList petList = new PetLinkedList();
        petList.addPet("P001", "Max", "Dog", 3);
        petList.addPet("P002", "Bella", "Cat", 2);
        petList.displayPets();
        LinearSearch.searchByName(petList, "Max");

        // 2 Demonstration
        ActivityStack stack = new ActivityStack();
        stack.pushActivity("Registered new client profile");
        stack.pushActivity("Updated vaccination record");
        stack.undo();
        AppointmentQueue queue = new AppointmentQueue();
        queue.enqueue("Appointment for Max @ 10:00 AM");
        queue.dequeue();
        BubbleSort.sortAges(new int[]{5, 2, 8, 1, 9});

        //3 Demonstration
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(105, "Rocky");
        bst.insert(102, "Luna");
        bst.insert(108, "Charlie");
        bst.inorder();
        SelectionSort.sortWeights(new double[]{12.5, 4.2, 8.9, 6.1});

        //4 Demonstration
        AVLTree avl = new AVLTree();
        avl.insert(85, "Good Health Condition");
        avl.insert(92, "Excellent Vital Signs");
        avl.insert(70, "Requires Follow-up Checkup");
        avl.preorder();
        InsertionSort.sortFees(new double[]{1500.0, 500.0, 1200.0, 800.0});

        // 5 Demonstration
        Graph graph = new Graph();
        graph.addEdge("Reception", "ConsultationRoom");
        graph.addEdge("Reception", "Pharmacy");
        graph.addEdge("ConsultationRoom", "SurgeryUnit");
        graph.display();
        graph.bfs("Reception");
        graph.dfs("Reception");
        int[] medIds = {402, 101, 305, 204};
        MergeSort.sort(medIds, 0, medIds.length - 1);
        MergeSort.printArray(medIds);

        //  Demonstration
        HashTable hashTable = new HashTable();
        hashTable.put("MC-98765", "Max - Golden Retriever");
        hashTable.get("MC-98765");
        SetADT set = new SetADT();
        set.addTag("TAG-001");
        set.addTag("TAG-001"); // Duplicate test
        QuickSort.sort(new double[]{4500.0, 1200.5, 3000.0, 750.0}, 0, 3);

        System.out.println("\n====================================");
        System.out.println("   SYSTEM EXECUTION COMPLETED SUCCESSFULLY   ");
        System.out.println("=========================================");
    }
}
