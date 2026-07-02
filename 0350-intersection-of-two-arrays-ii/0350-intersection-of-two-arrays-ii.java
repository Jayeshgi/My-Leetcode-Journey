class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer,Integer> map = new HashMap<>();
        int arr[] = new int[nums1.length];

        for(int num : nums1){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
         int count =0;
        for(int i =0; i < nums2.length; i++){
           
           if(map.containsKey(nums2[i]) && map.get(nums2[i]) > 0){
               arr[count] = nums2[i];
                count++;
               map.put(nums2[i], map.get(nums2[i]) - 1);
            }
        }
        return Arrays.copyOf(arr, count);
    }
}