/*Napiši metodo,  ki ima za parameter niz znakov ter črko in vrne logično boolean vrednost,
 ki pove, če se črka nahaja v nizu.
*/
import java.util.*;
public class M12{

		
		public static boolean jeCrka(String niz, char ch){
			int x=niz.indexOf(ch);
			if(x!=-1)
				return true;
			else
				return false;

		}
		public static boolean jeCrka1(String niz, char ch){
			return niz.contains(ch+"");

		}
		public static boolean jeCrka2(String niz, char ch){
			boolean b=false;
			for(int i=0; i<niz.length();i++){
				if(niz.charAt(i)==ch){
					b=true;
				}
			}
			return b;
		}
		public static void main(String[] args){
			boolean b=jeCrka("Abrakadabra", 'b');
			System.out.println(b);
			boolean b1=jeCrka1("Abrakadabra", 'b');
			System.out.println(b1);
			boolean b2=jeCrka2("Abrakadabra", 'b');
			System.out.println(b2);
		}
}