
let reversedOrder=function rotate(arr,k){
    console.log(`Array before rorating : ${arr}`);
    k%=arr.length;
    reverse(arr,0,arr.length-1);
    reverse(arr,0,k-1);
    reverse(arr,k,arr.length-1);
    return arr;
}


function reverse(arr,start,end){
    while (start<=end){
        let temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;
        start++;
        end--;
    }
}
console.log(`Array after rotating : ${reversedOrder([1,2,3,4,5,6,7],3)}`);