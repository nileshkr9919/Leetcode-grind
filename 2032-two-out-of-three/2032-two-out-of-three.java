class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();
        Set<Integer> set3 = new HashSet<>();

        Set<Integer> res = new HashSet<>();

        for (int i = 0; i < nums1.length; i++) {
            set1.add(nums1[i]);
        }

        for (int i = 0; i < nums2.length; i++) {
            set2.add(nums2[i]);
        }

        for (int i = 0; i < nums3.length; i++) {
            set3.add(nums3[i]);
        }

        for (int i = 0; i < nums1.length; i++) {
            int c = 0;
            if (set1.contains(nums1[i]))
                c++;
            if (set2.contains(nums1[i]))
                c++;
            if (set3.contains(nums1[i]))
                c++;

            if (c >= 2)
                res.add(nums1[i]);
        }

        for (int i = 0; i < nums2.length; i++) {
            int c = 0;
            if (set1.contains(nums2[i]))
                c++;
            if (set2.contains(nums2[i]))
                c++;
            if (set3.contains(nums2[i]))
                c++;

            if (c >= 2)
                res.add(nums2[i]);
        }

        for (int i = 0; i < nums3.length; i++) {
            int c = 0;
            if (set1.contains(nums3[i]))
                c++;
            if (set2.contains(nums3[i]))
                c++;
            if (set3.contains(nums3[i]))
                c++;

            if (c >= 2)
                res.add(nums3[i]);
        }

        return new ArrayList<Integer>(res);
    }
}