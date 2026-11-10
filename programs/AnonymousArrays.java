public class AnonymousArrays{
	public int sum(int[] x){
		int total=0;
		for(int i=0;i<x.length;i++){
			total+=x[i];
		}
		return total;
	}
	public static void main(String[] args){
		AnonymousArrays ar=new AnonymousArrays();
		int ans=ar.sum(new int[]{1,2,3,4,5});
		System.out.println("SUM : " + ans);
	}
}