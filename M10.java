/*Napiši 3 metode, ki vrnejo vsoto števk danega števila, maksimalno in 
mimimalno števko prebranega števila. Primerno jih kliči iz metode main. 
*/
import java.util.*;
public class M10{

		
		public static int najStevka(int x){
			int m=0;
			while(x>0){
				if(x%10>m)
					m=x%10;
				x=x/10;
			}
			return m;
		}
		public static int najmStevka(int x){
			int m=9;
			while(x>0){
				if(x%10<m)
					m=x%10;
				x=x/10;
			}
			return m;
		}
		public static int vsotaStevka(int x){
			int vs=0;
			while(x>0){
					vs=vs+x%10;
				x=x/10;
			}
			return vs;
		}


		public static void main(String[] args){
			int y=najStevka(30243);
			int y1=najmStevka(30243);
			int y2=vsotaStevka(30243);
			System.out.println(y);
			System.out.println(y1);
			System.out.println(y2);
		}
}