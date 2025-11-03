package p2;

public class P2_main {
	public static void main (String[] args) {
		int a=50, b=50, c=100, d=0;
		
		boolean E1 = a==b;
		boolean E2 = a==b || a==c;
		boolean E3 = a+b>=c;
		boolean E4 = a+b+c>=100;
		
		if (E1==true) {
			d++;
		}
		if (E2==true) {
			d++;
		}
		if (E3==true) {
			d++;
		}
		if (E4==true) {
			d++;
		}
		System.out.println(d);
	}
}
