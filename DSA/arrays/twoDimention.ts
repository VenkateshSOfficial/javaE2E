function twoDimention(arr:number[][]):void{
    for(let row=0;row<arr.length;row++){
        for(let column=0;column<arr[row].length;column++){
            console.log(arr[row][column]);
        }
        console.log();
    }
}

twoDimention([[1,2],[3,4,6,7,8],[5,6,8,5,0,1,2,5,6]]);