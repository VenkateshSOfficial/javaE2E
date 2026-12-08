public class ReverseArray{
    static void reverse(int[] arr,int start,int end){
        while(start<=end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
    public static void main(String[] args){
        int[] arr={10,20,30,40,50};
        System.out.println("before two pointer swapping");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        reverse(arr,0,arr.length-1);
        System.out.println("after two pointer swapping");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

    }
}