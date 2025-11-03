package h1;

public class H1_main {
	public static void main (String[]args) {
		double guthaben=-1000, monEingang=100;
		int rating=0;
		boolean warnhinweis=false, negativ=false;
		
		if (guthaben<0) {
			negativ=true;
			if(Math.abs(guthaben)<=monEingang) {
				rating+=1;
			}
			else {
				rating-=1;
				
		}
		}
		else if(guthaben>0) {
			rating+=3;
			negativ=false;
		}
		else if (guthaben==0) {
			rating+=2;
			negativ=false;
		}
		if(guthaben<0 && Math.abs(monEingang)<Math.abs(guthaben) && rating<0) {
			warnhinweis=true;
		}
		else {
			warnhinweis=false;
		}
		

		System.out.println("negativ: "+negativ);
		System.out.println("rating: "+rating);
		System.out.println("Warnhinweis: "+warnhinweis);
	}
}
