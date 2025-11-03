package h3;

public class H3_main {
	public static void main (String[]args) {
		int max=5, fix=2, wartend=3;
		boolean istVoll;
		
		if(fix<max && wartend>0) {
			 if(wartend>(max-fix)) {
				 wartend -=(max-fix);
				 fix=max;
				 istVoll=true;
			 }
			 else {
				 fix+=wartend;
				 wartend=0;
				 istVoll=(max==fix);
			 }	
		}
		else if(fix==max) {
			istVoll=true;
		}
		else {
			istVoll=false;
		}
		System.out.println("max: "+max);
		System.out.println("fix: "+fix);
		System.out.println("wartend: "+wartend);
		System.out.println("Voll: "+istVoll);
	}
}
