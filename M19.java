/*Napiši metodo stavekKiImaVecSam, ki vrne tisti stavek, ki ima več samoglasnikov. 
Metoda prejeme dva niza. Obvezna uporaba metode, ki se nahaja v drugem razredu (v nalogi 5).
*/
import java.util.*;
public class M19{
	public static String stavekKiImaVecSam(String niz1, String niz2){
		if(M5.stSam(niz1)>M5.stSam(niz2)){
			return niz1;
		}
		else{
			return niz2;
		}

	}

		public static void main(String[] args){
			Scanner sc=new Scanner(System.in);
			String g=sc.nextLine();
			String h=sc.nextLine();
			System.out.println(stavekKiImaVecSam(g, h));
		}
}