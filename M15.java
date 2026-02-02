/*Napiši program, ki na podlagi vnesenega števila izpiše ali je vneseno 
število praštevilo. Izdelaj metodo jePraštevilo, ki jo nato kličeš 
v glavni metodi.
*/
import java.util.*;
public class M15{

		
		public static boolean jePra(int x){
			int stD=0;
			for(int i=1; i<=x;i++){
				if(x%i==0){
					stD++;
				}
			}
			if(stD==2)
				return true;
			else
				return false;
		}

		public static void main(String[] args){
			boolean b=jePra(13);
			System.out.println(b);
		}
}