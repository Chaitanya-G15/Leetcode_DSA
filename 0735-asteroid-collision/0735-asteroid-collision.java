class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();

        for(int n : asteroids){
            if(n > 0 ){
                stack.push(n);
            }
            else{
                while(!stack.isEmpty() && stack.peek() > 0 && stack.peek() < -n){
                    stack.pop();
                }

                if(stack.isEmpty() || stack.peek() < 0){
                    stack.push(n);
                }

                if(stack.peek() == -n){
                    stack.pop();
                }
            }
        }

        int[] res = new int[stack.size()];
        int i = stack.size() - 1;

        while(!stack.isEmpty()){
            res[i--] = stack.pop();
        }

        return res;
    }
}