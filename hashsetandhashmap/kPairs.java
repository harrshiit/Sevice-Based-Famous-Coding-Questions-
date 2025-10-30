public class kPairs {
     public static int countValidPairs(int[] arr, int k) {
        Set<Integer> set = new HashSet<>();
        for (int num : arr) {
            set.add(num);
        }

        int count = 0;
        for (int num : arr) {
            if (set.contains(num - k)) {
                count++;
            }
        }

        return count;
    }

    
}
