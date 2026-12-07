//Fixed Size array -> int []a=new int[100]; int []a={10,20,30,40,50};

//Dynamic Sized Array -> Arraylist

/* *
* Operations ->

* Search -> a loop and search element and return the index if not found then return -1;(sort o(log n) and unsorted O(n))
* dlete an element
* delete or get ith element
* insert element
* 
*/

//1. Largest index in array
//Naive
static int getLargest(int arr[]){
    int n=arr.length;
    for(int i=0;i<n;i++){
        boolean flag = true; //assumeing the first element is largest
        for(int j=0;j<n;j++){
            if(arr[j]>arr[i]) { flag=false; break;} 
        }
        if(flag==true) {return i;}
    }
    return -1;
}
//better
static int getLargest(int[] arr) {
    if (arr.length == 0) return -1;
    int maxIndex = 0;
    for (int i = 1; i < arr.length; i++) {
        if (arr[i] > arr[maxIndex]) {
            maxIndex = i;
        }
    }
    return maxIndex;
}


// 2. Check if array is sorted
// Naive
static boolean isSorted(int arr[]){
    int n=arr.length;
    for(int i=0; i<n; i++){
        for (int j=i+1; j<n; j++) {
            if(arr[j]<arr[i]) return false;
        }
    }
    return true;
}

//Better -> check previous element
static boolean isSorted(int[] arr) {
    int n = arr.length;
    for (int i = 0; i < n - 1; i++) {
        if (arr[i + 1] < arr[i]) {
            return false;
        }
    }
    return true;
}


//3. Second Largest Element index return
//Naive
static int secondLargestIndex(int arr[]){
    //find index of largest first useing getLargest()
    int n=arr.length;
    int largest=getLargest(arr);
    int res=-1;
    for(int i=0; i<n; i++){
        if( arr[i] != largest){
            if(res==-1) { res=i; }
            else if(arr[i]>arr[res]){res=i;}
        } 
    }
    return res;
}

//better
static int secondLargestIndex(int arr[]){
    int res=-1, largest=0;
    for(int i=1;i<n;i++){
        if(arr[i]>arr[largest]){
            res=largest;
            largest=i;
        }
        else if(arr[i] != arr[largest]){
            if(arr[i]==-1 || arr[i] > arr[res]){
                res=i;
            }
        }
    }
    return res;
}

//4. Reverse an array
static void reverse(int arr[]){
    int l=0,r=arr.length -1;
    while(l<r){
        int temp=arr[l];
        arr[l]=arr[r];
        arr[r]=temp;
        l++; r++;
    }
}
//5. Remove duplicate from sorted array
//Naive
static int rmvDup(int arr[]){
 int n=arr.length;
 int temp =new int[n];
  temp[0]=arr[0];
  int res=1;
  for (int i=1;i<n;i++){
    if(temp[res-1]!=arr[i]){
        temp[res]=arr[i];
        res++;
    }
  }
  for (int i=0;i<res;i++){
    arr[i]=temp[i];
  }
  return res;
}

//better
static int rmvDup(int arr[]){
 int n=arr.length;
 int res=1;
 for (int i=0;i<n;i++){
    if(arr[i]!=arr[res-1]){
        arr[res]=arr[i];
        res++;
    }
 }
 return res;
}


//6. Left rotate an array by one
void leftRotate(int arr[]){
    int n=arr.length;
    int temp=arr[0];
    for(int i=1; i<n;i++){
        arr[i-1]=arr[i];
    }
}
//7. Left rotate an array by D
//Naive soltin is Rotate by one calls d times
//better -> take a temp array and copy first d elements then move and push back.
//Best
static void leftRotate(int[] arr, int n, int d) {
    reverse(arr, 0, d - 1);
    reverse(arr, d, n - 1);
    reverse(arr, 0, n - 1);
}

static void reverse(int[] arr, int low, int high) {
    while (low < high) {
        int temp = arr[low];
        arr[low] = arr[high];
        arr[high] = temp;

        low++;
        high--;
    }
}


//8. Move zeros at the end
static void moveZeros(int[] arr) {
    int j = 0;

    for (int i = 0; i < arr.length; i++) {
        if (arr[i] != 0) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            j++;
        }
    }
}