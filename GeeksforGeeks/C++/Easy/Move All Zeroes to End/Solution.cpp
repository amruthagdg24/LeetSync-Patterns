void pushZerosToEnd(int arr[], int n) {
    int ind = 0;
    for(int i=0; i<n; i++){
        if(arr[i] != 0){
            arr[ind] = arr[i];
            if(i != ind){
                arr[i] = 0;
            }
            ind++;
        }
    }
}