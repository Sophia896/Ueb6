package h1;

public class H1_main {
	public static void main (String [] args) {
		int a[]= {1,2,4,4};
		int b[] = {4,3,2,1};
		boolean x= isMirrorArray(a,b);
				System.out.println (x);
	}

	public static boolean isMirrorArray( int [] a, int [] b) {
		
		if (a.length != b.length) return false; 
	
		int c=0;
		for (int i=0; i<a.length; i++) {
			int k = b.length-1-i;
			if (a [i] == b[k]) c++;
		}
		if (c==a.length) { return true;
		} else { return false; }
		
	}
	}