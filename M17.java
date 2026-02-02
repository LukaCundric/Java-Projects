/*Sestavi metodo, ki bo za dano naravno število n izpisal vsa naravna števila 
med a in b, za katera je vsota števk (v desetiškem sestavu) enaka n. a, b 
in n so parametri metode. UPORABI METODO, ki si jo sestavil v nalogi 
10 in se nahaja v drugem razredu.
*/
import java.util.*;
public class M17{
	public static void izpis(int a, int b, int n){
		for(int i=a;i<=b;i++){
			if(M10.vsotaStevka(i)==n)
				System.out.println(i);
		}
		
		
		
	}
		public static void main(String[] args){
			izpis(20, 50, 5);
		}
}