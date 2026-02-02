/*Napiši metodo, ki prejme stavek in vrne tisto besedo, ki ima največ samoglasnikov. 
Obvezna uporaba metode, ki se nahaja v drugem razredu (v nalogi 5).
*/
import java.util.*;
public class M20{
	public static String metoda(String niz){
		String tab[]=niz.split(" ");
		String beseda="";
		int stSamMax=0;
		for(int i=0;i < tab.length;i++){
			if(M5.stSam(tab[i])>stSamMax){
				stSamMax=M5.stSam(tab[i]);
					beseda=tab[i];
			}
		}
		return beseda;

	}

		public static void main(String[] args){
			Scanner sc=new Scanner(System.in);
			String g=sc.nextLine();
			System.out.println(metoda(g));
		}
}