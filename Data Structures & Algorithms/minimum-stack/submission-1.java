class MinStack {
    private ArrayList <Integer> x = new ArrayList <>();
    int size;
    public MinStack() {
        size = 0;
    }
    
    public void push(int val) {
        x.add(val);
        size++;
    }
    
    public void pop() {
        size--;
        x.remove(size);
    }
    
    public int top() {
        return x.get(size-1);
    }
    
    public int getMin() {
        return Collections.min(x);
    }
}
