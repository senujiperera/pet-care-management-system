package PetClass5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PetGraph{
    private Map<String, List<String>> adjList = new HashMap<>();

    public void addService(String service) {
        adjList.putIfAbsent(service, new ArrayList<>());
    }

    public void addConnection(String service1, String service2) {
        adjList.putIfAbsent(service1, new ArrayList<>());
        adjList.putIfAbsent(service2, new ArrayList<>());
        adjList.get(service1).add(service2);
        adjList.get(service2).add(service1);
    }

    public void displayGraph() {
        System.out.println("--- Pet Care Service Connections (Graph) ---");
        for (String node : adjList.keySet()) {
            System.out.println(node + " -> " + adjList.get(node));
        }
    }
}