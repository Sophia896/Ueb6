package h3;

public class H3_main {

	public static void main(String[] args) {
		int [] a = {1,3,3,4};
		int [] b = {4,3,3,1};
		boolean x = compareArraysVal(a,b);
		System.out.println(x);
	}
	public static boolean compareArraysVal (int [] a, int b []) {
		if (a.length != b.length) { return false; }
	
		for (int i = 0; i< a.length; i++) {
			int value = a[i];
			int countA = 0;
			int countB = 0;
			
			for (int j = 0; j< a.length; j++) {
				if (value == a [j]) countA++ ;
			}
				for (int k = 0; k< b.length; k++) {
					if (value == b [k]) countB++; 
					
				
			}
				
			
	 if (countA != countB ) return false;
		}
	
		return true;

}
}
