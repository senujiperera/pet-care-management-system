package PetClass5;

public class BinarySearch{
    public static int searchPetId(int[] sortedIds, int targetId) {
        int left = 0;
        int right = sortedIds.length - 1;

        while (left <= right){
            int mid = left + (right - left) / 2;

            if (sortedIds[mid] == targetId) {
                return mid; // Found
            }
            if (sortedIds[mid] < targetId) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1; // Not found
    }
}