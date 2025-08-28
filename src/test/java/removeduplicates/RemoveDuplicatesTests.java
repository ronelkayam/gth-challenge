package removeduplicates;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;


public class RemoveDuplicatesTests {

    @Test
    public void testWithDuplicates() {
        RemoveDuplicates remover = new RemoveDuplicates();
        int[] nums = {1, 1, 2};
        int uniqueCount = remover.removeDuplicates(nums);

        assertEquals(2, uniqueCount);
        assertEquals(1, nums[0]);
        assertEquals(2, nums[1]);
    }

    @Test
    public void testLongArray() {
        RemoveDuplicates remover = new RemoveDuplicates();
        int[] nums = {0,0,1,1,1,2,2,3,3,4};
        int uniqueCount = remover.removeDuplicates(nums);

        assertEquals(5, uniqueCount);
        int[] expectedUnique = {0,1,2,3,4};
        for (int i = 0; i < uniqueCount; i++) {
            assertEquals(expectedUnique[i], nums[i]);
        }
    }

    @Test
    public void testEmptyArray() {
        RemoveDuplicates remover = new RemoveDuplicates();
        int[] nums = {};
        int uniqueCount = remover.removeDuplicates(nums);
        assertEquals(0, uniqueCount);
    }

    @Test
    public void testSingleElement() {
        RemoveDuplicates remover = new RemoveDuplicates();
        int[] nums = {42};
        int uniqueCount = remover.removeDuplicates(nums);
        assertEquals(1, uniqueCount);
        assertEquals(42, nums[0]);
    }
}
