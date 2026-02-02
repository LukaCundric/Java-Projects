/*Napiši metodo izpisPrastevil(a,b), ki izpiše vsa praštevila med številoma a in b. 
Obenem pa tudi napiši metodo stPrastevil(tab), ki vrne število praštevil 
v prejeti tabeli tab. Uporabi že narejeno metodo jePrastevilo iz prejšnje naloge. 
Za tabelo lahko vzameš int[] t={12,13,7,45,41,3,2,87,89};
*/
import java.util.*;
public class M16{

		
		public static void izpisPra(int a, int b){
			for(int i=a; i<=b;i++){
				if(M15.jePra(i)==true){
						System.out.print(i+" ");
				}
			}
		}
		public static int stevilopr(int[] tab){
			int st=0;
			for(int i=0;i<tab.length;i++){
				if(M15.jePra(tab[i]))
					st++;
			}return st;
		}

		public static void main(String[] args){
			izpisPra(1, 100);
			System.out.println();
			int[] tab={12,13,7,45,41,3,2,87,89};
			System.out.println(stevilopr(tab));
		}
}