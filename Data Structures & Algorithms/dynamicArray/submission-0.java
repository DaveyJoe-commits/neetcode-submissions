class DynamicArray {
    int[] arr;
    int capacity;
    int length;

    public DynamicArray(int capacity) {
        arr = new int[capacity];
        length = 0;
        this.capacity = capacity;
    }

    public int get(int i) {
        return arr[i];
    }

    public void set(int i, int n) {
        arr[i] = n;
    }

    public void pushback(int n) {
        if(getSize() == capacity){
            resize();
            arr[getSize()] = n;
        }
        else{
            arr[getSize()] = n;
        }
        length++;

    }

    public int popback() {
        length--;
        return arr[getSize()];
    }

    private void resize() {
        capacity *= 2;
        int[] doubled = new int[capacity];
        for(int i=0; i<arr.length;i++){
            doubled[i] = arr[i];
        }
        arr = doubled;
    }

    public int getSize() {
        return length;
    }

    public int getCapacity() {
        return capacity;
    }
}
