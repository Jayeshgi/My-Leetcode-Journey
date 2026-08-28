class Solution {
    public int largestInteger(int num) {
      PriorityQueue<Integer> even = new  PriorityQueue<>(Collections.reverseOrder());  
      PriorityQueue<Integer> odd = new PriorityQueue<>(Collections.reverseOrder());  
      String s= Integer.toString(num);
      for(char c : s.toCharArray()){
        int number  = c -'0';
        if(number % 2==0){
            even.add(number);
        }
        else{
            odd.add(number);

        }
      }
      StringBuilder sb = new StringBuilder();
        
         for(char c : s.toCharArray()){
        int number  = c -'0';
        if(number % 2==0){
            sb.append(even.poll());
        }
        else{
            sb.append(odd.poll());
        }
         }
      
      return Integer.parseInt(sb.toString());
    }
}