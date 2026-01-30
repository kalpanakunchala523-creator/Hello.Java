
 class hybrid {
   public static void main(String[] args) {
	   Daughter D = new Daughter();
	   System.out.println(D.gender);
	   D.print();
	   
	   GrandDaughter G = new GrandDaughter();
	   System.out.println(G.gender);
	   G.print();
	   
	    }
}
class Father{
	char gender = 'M';
	void print() {
		System.out.println("parent class");
		
	}
}
class Daughter extends Father{
	char gender = 'F';
	}
class son extends Father{
	char gender ='M';

}
class GrandDaughter extends Daughter{
void print() {
	
}
		
	}
	