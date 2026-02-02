/*18. Celo pozitivno število je popolno, če je enako vsoti vseh svojih deliteljev, 
razen števila samega. Tako je na primer število 6 popolno. 
Delitelji števila 6 so 1, 2, 3 in 6. Vsota deliteljev števila 6 brez števila samega je
 enaka 1 + 2 + 3 = 6. Napišite metodo jePopolno, ki za dano celo pozitivno 
 število vrne true, če je število popolno, in false, če ni popolno. 
 Napiši tudi metodo izpisPopolnihSt(int sp, int zg), ki izpiše vsa 
 popolna števila iz intervala npr.:  od 1 do 10000.
*/
import java.util.*;
public class M18{
	public static boolean jepopolno(int x){
		int vsD=0;
		for(int i=1;i<=x/2;i++){
			if(x%i==0)
				vsD=vsD+i;
		}
		if(vsD==x){
			return true;
		}
		else{
			return false;
		}
	}
		public static void izpisPopolnihSt(int a, int b){
		for(int i=a;i<=b;i++){
			if(M18.jepopolno(i))
				System.out.println(i);
		}
		}
		public static void main(String[] args){
			Scanner sc=new Scanner(System.in);
			int g=sc.nextInt();
			int h=sc.nextInt();
			izpisPopolnihSt(g, h);
		}
}