/*Sestavi metodo, ki vrne indeks največjega števila v dani 
tabeli oz. seznamu celih števil. 
*/

import java.util.*;
public class M6{

		
		public static int indexNajSt(int[] t){
				int index=0;
				int m=t[0];
				for(int i=0; i<t.length;i++){
					if(t[i]>m){
						index=i;	
					}
				}
				return index;
		}
		public static int najSt(int[] t){ //najvecje stevilo v tabeli
			
				return t[indexNajSt(t)];
		}

		public static void main(String[] args){
			int[] tab={8,7,3,-1,10,6,3,2,1};
			System.out.println(indexNajSt(tab));
			System.out.println(najSt(tab));
		}
}