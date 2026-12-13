// 5 Basic Sorts 
// Bubble Sort
/**
 * Basic IDEA -> Each pass we just send the largest element in last index
 * Start with a n^2 loop where i=0->n and j=0->n-1
 * now each action of ja we will compare [j] & [j+1] and swap both
 * 
 * Optimization - here j can be o -> n-i-1 bcz end i'th elements are already sorted 
 */

//Code : 
void sort(int arr[]){
    int n=arr.length;

    for(int i=0;i<n; i++){
        for (int j=0; j<n-i-1; j++){
            if(arr[j]>arr[j+1]){
              swap(arr[j],arr[j+1]);
            }
        }
    }
} 

//Selection Sort
/**
 * Basic IDEA -> Find the min element and put in the 0-1-2... indexes
 * Start with a n^2 array where i start with 0->n
 * inside the i'th loop, i'th is the place where we put our min element each pass so consider i'th element is the lowest already
 * so took a variable min_ind=i, then start the j loop i->n
 * in j loop we have to checkmost smaller number and remeber it's index in min ele
 * after j loop complete , min_ind have smalles ele and i index is the position so swap(arr[i],arr[min_ind])  
 */
//code:
void sort(int arr[]){
    int n=arr.length;
    for(int i=0;i<n;i++){
        int min_ind=i;
        for(int j=i;j<n;j++){
            if(arr[min_ind]>arr[j]){min_ind=j;}
        }
        swap(arr[min_ind],arr[i]);
    }
}


//Insertion Sort
/**
 * Basic IDEA -> m=try to maintain a sorted path in left, and pick ele from right and place in sorted part
 * start with a loop i=1->n [now as 0th index will be the place where we put the lowest number and make the ;eft side sorted and continune this way]
 * after i'th loop stat will have 2 variable one for key=arr[i] ele and j will always start from i-1  
 * [form 0 to i-1 is our sorted part and there we have to place our new ele]
 *  start loop it will run till j>=0 && arr[j] > key
 *  now move the j bacward till find the place for key and also shift elements in sorted path towards right
 * after this j loop ends the (j+1) points to the empty place and we will place our key at the end 
 */
//Code
void sort(int arr[]){
    int n=arr.length;
    for (int i=1;i<n;i++){
        int key=arr[i];
        int j=i-1;
        while(j>=0 && arr[j]>key){
            arr[j+1]=arr[j];
            j--;
        }
        arr[j+1]=key; //j could be -1 
    }
}



//Merge sort
/**
 * Merge function : simple two sorted array get merge in a temprary array using the 2 index pointer in each array until any one of them hit end
 *                  so as one will hit end other one simple copy paste
 */
void merge(int a[], int b[]){// if send low, mid, high then n=mid-low+1, m=high-mid;
    int n=a.length;
    int m=b.length;
    int i=0; int j=0;
    int x=0;
    int temp[]=new int[n+m];

    while(i<n && j<m){
        if(a[i]<=b[j]){ temp[x]=a[i]; i++;}
        else { temp[x]=b[j]; j++;}
        x++;
    }
    while(i<n){
        temp[x]=a[i];
        i++; x++;
    }
    while(j<m){
        temp[x]=b[j];
        j++; x++;
    }
}
/**
 * Merge Sort: Break the array by 2 and call merge function
 * Divide and Conquer pattern so , divide the array and call 2 parts for merge
 * make the recursion tree to understand better
 */

void mergeSort(int arr[],int l, int r){
    if(r>l){return;}
    int mid=(l+r)/2;
    mergeSort(arr,l,mid);
    mergeSort(arr,mid+1,r);
    merge(arr,l,mid,r);
}


//Quick Sort
/**  it will have differetn partitions algo [this actually point a element that will placed to its correct position]
 * at first all partiotions theory then each quck sort theory
 * 1. Naive partition -> make a temp array, a pointer to traverse the array, all elements lower than index P send its left then add P index ele then add oother elements 
 * (*) In other two traverse array only once.
 * 2. Lomuto Partition -> we consider last ele is the pivot ele, based on this all smallest of that store left dise of array then in the end shift the pivot ele in the end of left array.
 * 3. Hoare Partition -> we consider first element is the pivot
 *                       - i starts at l-1 and moves forward.
                         - j starts at h+1 and moves backward.
                         - i stops when it finds an element greater than or equal to pivot.
                         - j stops when it finds an element smaller than or equal to pivot.
                         - Swap those elements if i < j.
                         - Return j when i >= j.
*/

void naiveP(int arr[], int l, int h, int p){
    int temp[h-l+1], ind=0;
    for (int i=l;i<=h;i++){
        if(arr[i]<=arr[p] && i!=p){
            temp[ind]=arr[i];
            ind++;
        }
    }
    temp[index++] = arr[p];
    
    for (int i = l; i <= h; i++) {
        if (arr[i] > arr[p]) {
            temp[index] = arr[i];
            index++;
        }
    }
}

int LomutoP(int arr[], int l, int h){
    int p_ele=arr[h];
    int i=l-1;

    for(int j=l;j<=h-1;j++){
       if(arr[j]<p_ele){
         i++;
         swap(arr[i],arr[j]);
       }
    }
    swap(arr[i+1],arr[h]);
    return i+1;

}

int HoareP(int arr[], int l, int h){
   int p_ele=arr[l];
   int i=l-1,j=h+1;

   while(true){
    do{ i++; }while(arr[i]<p_ele)

    do{ j--; }while(arr[j]>p_ele)
    if(i>=j){return j;}
    swap(arr[i],arr[j])
   }
}


// Sorting with Lomuto 
void LQSort(int arr,int l,int h){
   if(l>=h){return;}
    int p = LomutoP(arr, l, h);
    //p index  have its element now call for its left and right
    quickSortLomuto(arr, l, p - 1);
    quickSortLomuto(arr, p + 1, h);
}

// sorting with hoares
void quickSortHoare(int arr[], int l, int h) {

    if (l < h) {

        int p = HoareP(arr, l, h);
        //Hoare returns the partition boundary, NOT the pivot's final sorted index.
        quickSortHoare(arr, l, p);
        quickSortHoare(arr, p + 1, h);
    }
}