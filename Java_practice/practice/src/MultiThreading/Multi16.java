package MultiThreading;

public class Multi16 {

	public static void main(String[] args) {
		/*
		 * reference copy
		 * it means there is two references pointing to the same object.
		 * stud and stud2 are references and the --new student(101,"avinash")-- is only one object
		 * if you want to change the values of stud2 it will always changeable in the stud
		 * -- thats why reference copying didn't use so much in real world--
		 */
		
		
		student stud=new student(101,"avinash");
		student stud2=stud;
		
		stud2.name="avya";
		stud2.id=102;
		
		System.out.println(stud+"\n");
		System.out.println(stud2);

	}
}
class student{
	int id;
	String name;
	public student(int id,String name){
		this.id=id;
		this.name=name;
		
	}
	@Override
	public String toString() {
		return "id=" + id + " name=" + name ;
	}
	
}