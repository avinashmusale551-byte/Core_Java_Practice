package MultiThreading;

public class Multi19 {

	public static void main(String[] args) throws Exception{
		
		address add=new address("pune","maharashtra","411023","nda road","7559133892");
		
		student3 stud=new student3(47260017,"avinash","A",add );
		
		student3 stud2=(student3)stud.clone();
		
		
		
		System.out.println(stud);
		
		System.out.println("-----------------------------------------------------");
		
		System.out.println(stud2);
		
		System.out.println("\n");
		
		System.out.println(stud.add.pincode="411035");
		System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++");
		System.out.println(stud2.add.pincode="411026");
		
		System.out.println("\nnow we will change the pincode of stud2:");
		System.out.println(stud.add.pincode="411036");
		System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++");
		System.out.println(stud2.add.pincode="411027");
		

	}	
	}


class student3 implements Cloneable{
	int id;
	String name;
	String div;
	address add;
	
	//student3 HAS-A address 
	public student3(int id,String name,String div,address add) throws Exception {
		
		
	if (name ==null || id<0 || div==null ||add==null) {
		throw new Exception("THIS FIELD CANNOT NULL");
	}
    this.id=id;
	this.name=name;
	this.div=div;
	this.add=add;

	}
	
	@Override
	public String toString() {
		return "id=" + id + " name=" + name + " div=" + div + " add : " + add ;
	}

	public Object clone() throws CloneNotSupportedException {
		student3 stud3=(student3)super.clone();
		stud3.add=(address)this.add.clone();
		return stud3;
	}
}

class address implements Cloneable{
	String city;
	String state;
	String pincode;
	String locality;
	String mobile;
	
	public address(String city, String state, String pincode, String locality, String mobile) {
		
		this.city = city;
		this.state = state;
		this.pincode = pincode;
		this.locality = locality;
		this.mobile = mobile;
	}

	@Override
	public String toString() {
		return "city=" + city + ", state=" + state + ", pincode=" + pincode + ", locality=" + locality
				+ ", mobile=" + mobile ;
	}
	public Object clone() throws CloneNotSupportedException {
		
		return super.clone();
	
	
}
	}
