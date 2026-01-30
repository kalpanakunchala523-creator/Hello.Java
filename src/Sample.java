  class Sample {
int rolno;
int marks;

Sample(){
	System.out.println("This is Default constructor");
	rolno = 71;
	marks = 50;
}
class construct{

}
public static void main(String[] args) {

	Sample obj = new Sample();
	System.out.println(obj.marks);
	System.out.println(obj.rolno);

}
}
  