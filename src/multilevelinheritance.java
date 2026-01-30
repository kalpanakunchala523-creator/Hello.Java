
public class multilevelinheritance {
public static void main(String[] args) {
	Daughter D = new Daughter();
	System.out.println(D.gender);
	D.print();
	
}
}
class GrandFather{
	char gender = 'M';
	void print() {
		System.out.println("parent class");
		
	}
	
}
class Mother extends GrandFather{
	char gender = 'F';
	}
class Daughter extends Mother{
	
}
