/*Sestavi metodo jePal(niz), ki za prebrani niz ugotovi, 
ali je palindrom. Metoda vrača true/false.
*/
import java.util.*;
public class M13{

		
		public static boolean jePal(String niz){
			StringBuffer sb=new StringBuffer(niz);
			sb.reverse();
			if(sb.toString().equals(niz)){
				return true;
			}else{
				return false;
			}
		}

		public static void main(String[] args){
			boolean b=jePal("lol");
			System.out.println(b);
		}
}