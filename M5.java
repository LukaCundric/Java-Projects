public class M5 {
	public static int stSam(String niz){
		int st = 0;
		niz=niz.toLowerCase();
		for (int i = 0; i < niz.length(); i++){
			
			char c = niz.charAt(i);
			if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
				st++;	
		}
		
		return st;
	}
	
	public static int stLocil(String niz){
		int st = 0;
		niz=niz.toLowerCase();
		for (int i = 0; i < niz.length(); i++){
			
			char c = niz.charAt(i);
			if (c == '.' || c == ',' || c == '!' || c == '?')
				st++;	
		}
		
		return st;
	}
	
	public static int stMalih(String niz){
		int st = 0;
		for (int i = 0; i < niz.length(); i++){
			char c = niz.charAt(i);
			if (Character.isLowerCase(c))
				st++;	
		}
		
		return st;
	}
	
	public static int stVelikih(String niz){
		int st = 0;
		for (int i = 0; i < niz.length(); i++){
			char c = niz.charAt(i);
			if (Character.isUpperCase(c))
				st++;	
		}
		
		return st;
	}
	
	public static int stDolzina(String niz){
		return niz.length();
	}
	
	public static int stBesed(String niz){
		int st = 0;
		for (int i = 0; i < niz.length(); i++){
			char c = niz.charAt(i);
			if (c == ' ')
				st++;	
		}
		
		return st + 1;
	}
	
    public static void main(String[] args) {
		String stavek = "A a";
        System.out.println(stSam(stavek));
		System.out.println(stMalih(stavek));
		System.out.println(stVelikih(stavek));
		System.out.println(stDolzina(stavek));
		System.out.println(stBesed(stavek));
		System.out.println(stLocil(stavek));
    }
}
