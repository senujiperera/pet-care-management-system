package PetClass2;
public class BubbleSort{
    public static void sortAges(int[] arr){
        int n = arr.length;
        for (int i = 0; i < n - 1; i++){
            for (int j = 0; j < n - i - 1; j++){
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println("\n--- Bubble Sorted Pet Ages --");
        for (int a : arr) System.out.print(a + " ");
        System.out.println();
    }
}