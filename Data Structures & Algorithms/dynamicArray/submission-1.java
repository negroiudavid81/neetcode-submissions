class DynamicArray {
    int[] arrayData;
    int capacity; 
    int size;
    public DynamicArray(int capacity) {
        this.arrayData = new int [capacity];
        this.capacity = capacity;
        this.size = 0;
    }

    public int get(int i) {
        return arrayData [i]; 
    }

    public void set(int i, int n) {
        arrayData[i] = n;
    }

    public void pushback(int n) {
        if (size == capacity){
            resize();
        }
        arrayData[size] = n;
        size++;
    }

    public int popback() {
        size--;
        int x = arrayData[size];
        arrayData[size] = 0;
        return x;
    }

    private void resize() {
        capacity = capacity * 2;
        int[] newArray = new int[capacity];
        for (int i = 0; i < capacity/2; i++) {
            newArray[i] = arrayData[i];
        }
        arrayData = newArray;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }
}
