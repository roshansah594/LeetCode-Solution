class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Stack<Integer> st= new Stack<>();
        Queue<Integer> q=new LinkedList<>();
        for(int i = sandwiches.length - 1; i >= 0; i--) {
            st.push(sandwiches[i]);
        }

        for(int stu:students){
            q.offer(stu);
        }
        int count=0;
        while(count<q.size() && !st.isEmpty() && !q.isEmpty()){
            if(q.peek()==st.peek()){
                q.poll();
                st.pop();
                count=0;
            }
            else{
                q.offer(q.poll());
                count+=1;
            }
        }
        return q.size();
    }
}