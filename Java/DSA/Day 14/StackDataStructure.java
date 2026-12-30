// Question Link :: https://www.geeksforgeeks.org/problems/stacks-operations/1

class MyStack {
    // Define your stack
    
    ArrayList<Integer> stack = new ArrayList<>();

    public void push(int x) {
        stack.add(x);
    }

    public void pop() {
        int size = stack.size();
        stack.remove(size - 1);
    }

        
    public int peek() {
        int size = stack.size();
        return stack.get(size - 1);
    }
        

    public int getSize() {
        return stack.size();
    }

    public boolean isEmpty() {
        if(stack.size() == 0) return true;
        else{
            return false;
        }
        
    }
}