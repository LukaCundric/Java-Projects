/*Sestavi program, ki vsebuje sledeče metode:
a) Metodo nakTabele(), ki vrne tabelo velikosti 10 naključnih števil med 1 in 100.
b) Metodo izpisTab(int[] t), ki izpiše poljubno tabelo
c) Metodo nakTabela1(int v, int a, int b), ki vrne poljubno tabelo naključnih števil med dvema poljubnima vrednostnima a in b (formalni argumenti metode so velikost tabele, spodnji in zgornji interval generiranih števil)
d) Metodo vsotaElementov(int[] t), ki vrne vsoto vseh elementov tabele (uporabi jo za izračun obeh tabel)
e) Metodo minT(int[] t), ki vrne najmanjsi element tabele
f) Metodo popraviTabelo(int[] t), ki poveča vse elemente v tabeli za 100.
g) Metodo prepisElementov(int[] t), ki prepiše elemente v novo tabelo tako, da bodo v novi tabeli najprej elementi, ki imajo v prvi tabeli indekse 0, 2, 4, ...., potem pa še elementi z lihimi indeksi.
Če ima prvotna tabela elemente 2, 4, 23, 5, 45, 6, 8 so v novi tabeli elementi razporejeni kot 2, 23, 45, 8, 4, 5, 6.
V glavni metodi uporabi/kliči vse izdelane metode.
*/
import java.util.*;
public class MR1{
	public static void izpisTab(int[] tab){ // b naloga
		for(int x:tab){
			System.out.printf("%4d",x);
		}
		System.out.println();
	}
	public static int[] nakTabele(){   //a naloga 
		int[] tab=new int[10];
		for(int i=0; i<tab.length;i++){
			tab[i]=(int)(Math.random()*100+1);
		}
		return tab;
	}
		public static int[] nakTabele1(int v, int a, int b){ //c primer
		int[] tab=new int[v];
		for(int i=0; i<tab.length;i++){
			tab[i]=(int)(Math.random()*(b-a+1)+a);
		}
		return tab;
	}
		public static int vsotaElementov(int[] tab){ // d naloga
			int vs=0;
			for(int x:tab){
				vs=vs+x;
			}
			return vs;
	}
		public static int minT(int[] tab){ //e naloga
			int m=tab[0];
			for(int x:tab){
				if(x<m)
					m=x;
			}
			return m;
		}
		public static int[] popraviTabelo(int[] tab){ //f naloga
				for(int i=0; i<tab.length;i++){
				tab[i]=tab[i]+100;
				}
			return tab;
		}
		public static int[] prepisElementov(int[] tab){ //g naloga
				int[] nova=new int[tab.length];
				int x=0;
				for(int i=0; i<tab.length;i=i+2){  //sodi indexi
					nova[x]=tab[i];
					x++;
				}
				for(int i=1; i<tab.length;i=i+2){ //lihi indexi
					nova[x]=tab[i];
					x++;
				}
			return nova;
		}
		
		public static void main(String[] args){
			System.out.println("--------------------------------------------");
			int[] t=nakTabele();
			int[] tt=nakTabele();
			izpisTab(t);
			izpisTab(tt);
			System.out.println("--------------------------------------------");
			t=nakTabele1(15,15,20);
			izpisTab(t);			
			int y=vsotaElementov(t);
			System.out.println("Vsota vseh elemetov t table je "+y);
			System.out.println("Najmanjsi element t tabele je "+minT(t));
			izpisTab(popraviTabelo(t));
			izpisTab(prepisElementov(t));
			System.out.println("--------------------------------------------");
			tt=nakTabele1(5,10,40);
			izpisTab(tt);
			y=vsotaElementov(tt);
			System.out.println("Vsota vseh elemetov t table je "+y);
			System.out.println("Vsota vseh elemetov t table je "+minT(tt));
			izpisTab(popraviTabelo(tt));
			izpisTab(prepisElementov(tt));
			System.out.println("--------------------------------------------");
		}
}