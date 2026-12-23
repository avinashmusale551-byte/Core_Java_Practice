package MultiThreading;

public class Multi17 {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		/*
		 * shallow copy example-
		 * where we create copy of the stud object using clone method it is native method which is necessary to implements Cloneable interface 
		 * Cloneable interface is marker interface.
		 */
		student2 stud=new student2(101,"avinash");
		
		System.out.println(stud);
		
		student2 stud2=(student2)stud.clone();
		
		stud2.id=103;
		stud2.name="musale";
		System.out.println(stud2);

	}
}
class student2 implements Cloneable{
	int id;
	String name;
	
	public student2(int id,String name) {
		this.id=id;
		this.name=name;
	}
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	@Override
	public String toString() {
		return "id=" + id + " name= " + name ;
	}
	
}