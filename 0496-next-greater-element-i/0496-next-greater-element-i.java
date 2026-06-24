class Solution {
    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer,Integer> map = new HashMap<>();
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        for(int i = 1; i <nums2.length; i++){
            while(true){
                if(stack.isEmpty()){
                    stack.push(i);
                    break;
                }
                int idx = stack.peek();

                if(nums2[i] > nums2[idx]){
                    map.put(nums2[idx],nums2[i]);
                    stack.pop();

                }
                else{
                    stack.push(i);
                    break;
                }
            }
        }
        int res[] = new int[nums1.length];
        for(int i = 0; i< res.length; i++){
            if(map.containsKey(nums1[i])){
                res[i]=map.get(nums1[i]);
            }else{
                res[i]= -1;
            }
            
        }
        return res;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int nums1[] = new int[n1];
        for(int i = 0; i < n1; i++) nums1[i]= sc.nextInt();
        int n2 = sc.nextInt();
        int nums2[] = new int[n2];
        for(int i = 0; i < n2; i++) nums2[i]= sc.nextInt();
        nextGreaterElement( nums1, nums2) ;
    }
}