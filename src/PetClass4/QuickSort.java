package PetClass4;

public class QuickSort{
    public static void sortPrices(double[] arr, int low, int high) {
        if (low < high){
            int pi = partition(arr, low, high);
            sortPrices(arr, low, pi - 1);
            sortPrices(arr, pi + 1, high);
        }
    }

    private static int partition(double[] arr, int low, int high) {
        double pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++){
            if (arr[j] <= pivot){
                i++;
                double temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        double temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    public static void printArray(double[] arr){
        System.out.println("\n--- Quick Sorted Pet Treatment Prices ---");
        for (double price : arr) {
            System.out.print(price + " ");
        }
        System.out.println();
    }
}
