import java.util.ArrayList;

public class FindDuplicates{
    public static ArrayList<Character> dups(String value){
        System.out.println("The String entered is : " + value);
        char[] arr=value.toCharArray();
        ArrayList<Character> seen=new ArrayList<>();
        ArrayList<Character> dups=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(seen.contains(arr[i])){
                if(!dups.contains(arr[i])){
                    dups.add(arr[i]);
                }
            }else{
                seen.add(arr[i]);
            }
        }
        return dups;
    }

    public static void main(String[] args){
        System.out.println("The duplicates are : " + dups("aaabcdeefghh"));
    }
}