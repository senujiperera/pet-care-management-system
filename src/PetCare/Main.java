package PetCare;

import PetClass1.CategoryArray;
import PetClass1.LinearSearch;
import PetClass1.PetLinkedList;
import PetClass2.ActivityStack;
import PetClass2.AppointmentQueue;
import PetClass3.SelectionSort;
import PetClass4.PetHashTable;
import PetClass4.QuickSort;
import PetClass5.BinarySearch;
import PetClass5.PetGraph;
import PetClass6.PetCareSystemMain;
import PetClass6.PetPriorityQueue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PetLinkedList petList = new PetLinkedList();
        ActivityStack stack = new ActivityStack();
        AppointmentQueue queue = new AppointmentQueue();
        PetHashTable petHashTable = new PetHashTable();
        PetPriorityQueue emergencyQueue = new PetPriorityQueue();

        PetCareSystemMain.displaySystemStatus();

        while (true) {
            System.out.println("\n1. Add Pet");
            System.out.println("2. View Services & Search Pet");
            System.out.println("3. Add Appointment & Activity");
            System.out.println("4. Billing & Rating");
            System.out.println("5. Clinic Map & Medicine Check");
            System.out.println("6. Emergency Case");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 0) {
                System.out.println("Exiting...");
                break;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Pet ID: ");
                    String id = sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Species: ");
                    String species = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    petList.addPet(id, name, species, age);
                    petHashTable.addPet(age, name);
                    petList.displayPets();
                }
                case 2 -> {
                    new CategoryArray().displayCategories();
                    System.out.print("Search Pet Name: ");
                    LinearSearch.searchByName(petList, sc.nextLine());
                }
                case 3 -> {
                    System.out.print("Activity note: ");
                    stack.pushActivity(sc.nextLine());
                    System.out.print("Appointment details: ");
                    queue.enqueue(sc.nextLine());
                    queue.dequeue();
                    stack.undo();
                }
                case 4 -> {
                    System.out.print("Treatment fee: ");
                    double fee = sc.nextDouble();
                    System.out.print("Service rating (1-5): ");
                    double rating = sc.nextDouble();
                    sc.nextLine();

                    double[] fees = {fee};
                    QuickSort.sortPrices(fees, 0, 0);
                    QuickSort.printArray(fees);

                    SelectionSort.sortRatings(new double[]{rating});
                }
                case 5 -> {
                    PetGraph graph = new PetGraph();
                    graph.addService("Reception");
                    graph.addService("Consultation");
                    graph.addService("Pharmacy");
                    graph.addConnection("Reception", "Consultation");
                    graph.addConnection("Consultation", "Pharmacy");
                    graph.displayGraph();

                    int[] stockIds = {101, 204, 305, 402};
                    System.out.print("Medicine ID to check (101, 204, 305, 402): ");
                    int medId = sc.nextInt();
                    sc.nextLine();
                    int idx = BinarySearch.searchPetId(stockIds, medId);
                    System.out.println(idx >= 0 ? "In stock (index " + idx + ")" : "Not in stock");
                }
                case 6 -> {
                    System.out.print("Emergency pet name: ");
                    String petName = sc.nextLine();
                    System.out.print("Severity (1 = critical, 5 = low): ");
                    int level = sc.nextInt();
                    sc.nextLine();

                    emergencyQueue.addEmergency(petName, level);
                    emergencyQueue.processNextEmergency();
                }
                default -> System.out.println("Invalid option.");
            }
        }

        sc.close();
    }
}