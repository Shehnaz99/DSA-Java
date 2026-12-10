
import java.util.HashMap;

public class ReplaceElementsInArray {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int i = 0; i < operations.length; i++) {
            int oldIndex = operations[i][0];
            int newIndex = operations[i][1];

            int index = map.get(oldIndex);
            nums[index] = newIndex;
            map.remove(oldIndex);
            map.put(newIndex, index);
        }

        return nums;
    }
}
