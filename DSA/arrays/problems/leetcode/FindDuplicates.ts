function findDuplicates(arr:string):string[]{
    let chars:string[]=[...arr];
    let seen:string[]=[]
    let dups:string[]=[];
    console.log(chars);
    for(let i=0;i<chars.length;i++){
        if(seen.includes(chars[i])){
            if(!dups.includes(chars[i])){
                dups.push(chars[i]);
            }
        }else{
            seen.push(chars[i]);
        }
    }
    return dups;
}

let val=findDuplicates("aabcddeff");
console.log(`The dups are : ${val}`);