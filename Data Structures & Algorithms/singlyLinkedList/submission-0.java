class LinkedList {
    public ArrayList<Integer> list;
    
    public LinkedList() {
        list = new ArrayList<>();
    }

    public int get(int index) {
        if (index < 0 || index >= list.size()) {
            return -1;
        }
        return list.get(index);
    }

    public void insertHead(int val) {
        list.add(0,val);
    }

    public void insertTail(int val) {
        list.add(val);
    }

    public boolean remove(int index) {
        if (index < 0 || index >= list.size()) {
            return false;
        }
        list.remove(index);
        return true;
    }

    public ArrayList<Integer> getValues() {
        return list;
    }
}
