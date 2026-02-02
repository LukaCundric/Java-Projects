/*8. Sestavi metodo, ki vrne indeks najdaljšega niza
 v dani tabeli nizov.
*/

import java.util.*;
public class M8{

		
		public static int indexNaj(String[] t){
			String najniz=t[0];
			int index=0;
			for(int i=0; i<t.length;i++){
				if(t[i].length()>najniz.length()){
					index=i;
					najniz=t[i];						
				}
			}
			return index;
		}

		public static void main(String[] args){
			String[] tab={"Sonce1234","Jutri1","Da","Nemogocejevse"};
			System.out.println(indexNaj(tab));
		}
}