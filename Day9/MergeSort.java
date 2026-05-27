package Day9;
public class MergeSort {
    public static void merge(int leftArray[],int rightArray[],int array[],int length){
        int leftSize=length/2;
        int rightSize=length-leftSize;
        int i=0,l=0,r=0;
        while(l<leftSize&&r<rightSize){
            if(leftArray[l]<=rightArray[r]){
                array[i++]=leftArray[l++];
            }else{
                array[i++]=rightArray[r++];
            }
        }
        while(l<leftSize) array[i++]=leftArray[l++];
        while(r<rightSize) array[i++]=rightArray[r++];
    }
    public static void mergeSort(int array[],int length){
        if(length<=1) return;
        int middle=length/2;
        int leftArray[]=new int[middle];
        int rightArray[]=new int[length-middle];
        for(int i=0;i<middle;i++){
            leftArray[i]=array[i];
        }
        for(int i=middle;i<length;i++){
            rightArray[i-middle]=array[i];
        }
        mergeSort(leftArray, middle);;
        mergeSort(rightArray,length-middle);;
        merge(leftArray, rightArray, array, length);

    }
    public static void main(String[] args) {
        int array[]={8,2,5,3,4,7,6,1};
        int length=array.length;
        mergeSort(array, length);
        for(int i=0;i<length;i++){
            System.out.print(array[i]);
        }

    }
}
