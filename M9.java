/*Napiši metodo, ki vrne spremenjeni niz. Niz spremenimo tako, da je vsaka
 beseda lihe dolžine napisana z velikimi črkami, besede sode dolžine 
 pa z malimi črkami. Besede so med seboj ločene z enim ali več presledki. 
 Namig: uporabi metodo split().
*/

import java.util.*;
public class M9{

		
		public static String spremeni(String niz){
			String[] tab=niz.split(" ");
			for(int i=0;i<tab.length;i++){
				String x=tab[i];
				if(x.length()%2==0)
					tab[i]=tab[i].toLowerCase();
				
				else
					tab[i]=tab[i].toUpperCase();
				
			}
			return String.join(" ",tab);
		}

		public static void main(String[] args){
			String stavekP=spremeni("Danes je petek jutri sobota");
			System.out.println(stavekP);
		}
}