
function swap(arr: number[], start: number, end: number): number[] {
    console.log(`Array before swapping : ${arr}`);
    while (start <= end) {
        let temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
        start++;
        end--;
    }
    return arr;
}

let inputArray: number[] = [12, 3, 4, 11]

let swappedArray = swap(inputArray, 0, inputArray.length - 1);
console.log(`Array after swapping : ${swappedArray}`);