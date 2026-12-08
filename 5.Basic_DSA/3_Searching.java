//Binary Search
static int search(int arr[], int z){
    int n=arr.length;
    int low=0, high=n-1;
    while(low<=high){
        int mid=(low+high)/2;
        if(z<mid){high=mid+1;}
        else if(z>mid){low=mid-1;}
        else{ return mid; }
    }
    return -1;
}


// Recursive Binary Search 
static int search(int arr[], int z, int low=0, int high=arr.length-1){
    int mid=(low+high)/2;
    if(arr[mid]==z){return mid;}
    else if(arr[mid]>z){ return search(arr,z,low,mid-1);}
    else if(arr[mid]<z){return search(arr,z,mid+1,high);}
    else {return -1;}
}