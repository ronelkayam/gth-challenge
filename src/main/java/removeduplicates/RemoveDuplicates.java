package removeduplicates;

import java.util.Arrays;

public class RemoveDuplicates {
    /*
    * The algorithm runs through the array once,
    *  doing a constant amount of work for each element.
    *  Because of this, the overall time complexity is O(n),
    *  where n is the size of the array.
    * */
    public int removeDuplicates(int[] sortedNums) {
        if (sortedNums.length == 0) return 0;

        int uniqueCount = 1;

        for (int currentIndex = 1; currentIndex < sortedNums.length; currentIndex++) {
            if (sortedNums[currentIndex] != sortedNums[uniqueCount - 1]) {
                sortedNums[uniqueCount] = sortedNums[currentIndex];
                uniqueCount++;
            }
        }
        return uniqueCount;
    }

    public static void main(String[] args) {
        RemoveDuplicates remover = new RemoveDuplicates();
        int[] example1 = {1, 1, 2};
        int unique1 = remover.removeDuplicates(example1);
        System.out.println("Unique count: " + unique1);
        System.out.println("Array after removal: " + Arrays.toString(Arrays.copyOf(example1, unique1)));

        int[] example2 = {0,0,1,1,1,2,2,3,3,4};
        int unique2 = remover.removeDuplicates(example2);
        System.out.println("Unique count: " + unique2);
        System.out.println("Array after removal: " + Arrays.toString(Arrays.copyOf(example2, unique2)));
    }
}
