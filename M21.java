/*Napiši metodo, ki prejme stavek in izpiše samo besede, ki vsebujejo crko a.
*/
import java.util.*;
public class M21{
	public static void izpis(String niz){
		String tab[]=niz.split(" ");
		for(int i=0;i < tab.length;i++){
			if(tab[i].contains("a")){
				System.out.println(tab[i]);
			}
		}

	}

		public static void main(String[] args){
			Scanner sc=new Scanner(System.in);
			String g=sc.nextLine();
			izpis(g);
		}
}