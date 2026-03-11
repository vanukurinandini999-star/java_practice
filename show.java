class show{
    public static void main(String[] args){
    int arr[]={10,25,14,56,35};
    int largest=0;
    for(int i=0;i<=3;i++){
        if(arr[i]>largest){
            largest=arr[i];
        }
    }
    System.out.println("largest number is"+largest);
}
}