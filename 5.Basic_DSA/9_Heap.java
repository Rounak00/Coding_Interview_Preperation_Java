// Heap
// minHea -> min ele at top to get removed
// maxHeap -> max ele at top to get removed

//Binary headp is a complete binary tree 
// Typically store as an array
// left(i)= 2i+1
// right(i)= 2i+2
// parent(i) = (i-1)/2
// We want to find the last index that has at least one child. (size - 2) / 2


class MinHeap{
    int arr[];
    int size;
    int capacity;

    MinHeap(int i){
        capacity=i;
        size=0;
        arr=new int[i];
    }

    int left(int i){return 2*(i+1);}
    int right(int i){return 2*(i+2);}
    int parent(int i){return (i-1)/2;}

    void swap(int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }


   void insert(int x) { // O(log n) - n is size here
        if (capacity == size) {
            System.out.println("Heap is already full.");
            return;
        }

        size++;
        arr[size - 1] = x;

        for (int i = size - 1; i != 0 && arr[parent(i)] > arr[i]; ) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    void minHeapify(int i) { // O(log n) 
        int lt = left(i);
        int rt = right(i);
        int smallest = i;

        if (lt < size && arr[lt] < arr[smallest]) {
            smallest = lt;
        }

        if (rt < size && arr[rt] < arr[smallest]) {
            smallest = rt;
        }

        if (smallest != i) {
            swap(i, smallest);
            minHeapify(smallest);
        }
    }

    int extractMin(){
        if (size==0){return Integer.MAX_VALUE}
        if(size==1){
            size--;
            return arr[0];
        }
        else{
            swap(0,i-1);
            size--;
            minHeapify(0);
            return arr[size];
        }
    }

    void decreaseKey(int i,int x){
        arr[i]=x;
        while(i!=0 && arr[parent(i)]>arr[i]){
            swap(i,parent(i));
            i=parent(i);
        }
    }

    void buildHeap(){// O(n)
        for(int i=(size-2)/2;i>=0;i--){
            minHeapify(i);
        }
    }
   
    void delete(int i) {
        decreaseKey(i, Integer.MIN_VALUE);
        extractMin();
    }

}




