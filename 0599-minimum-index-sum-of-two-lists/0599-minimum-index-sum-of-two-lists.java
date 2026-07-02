class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {

        Map<String, Integer> map = new HashMap<>();
        List<String> list = new ArrayList<>();

        for (int i = 0; i < list1.length; i++) {
            map.put(list1[i], i);
        }

        int minsum = Integer.MAX_VALUE;

        for (int i = 0; i < list2.length; i++) {

            if (map.containsKey(list2[i])) {

                int sum = map.get(list2[i]) + i;

                if (sum < minsum) {
                    list = new ArrayList<>();
                    list.add(list2[i]);
                    minsum = sum;
                }
                else if (sum == minsum) {
                    list.add(list2[i]);
                }
            }
        }

        return list.toArray(new String[0]);
    }
}