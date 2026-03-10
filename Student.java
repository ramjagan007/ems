package Lesson1;

public class Student {
	
	String name;
	int id;
	int age;
	String bg;

	public static void main(String[] args) {
		Student jj=new Student();
		jj.name = "JJ";
		jj.id=1;
		jj.age=21;
		jj.bg="a+";
		
		Student d=new Student();
		d.name = "D";
		d.id=3;
		d.age=22;
		d.bg="B+";
		
		System.out.println(jj.name+" id is "+jj.id+" his age is "+jj.age+" is bg "+jj.bg);
		
		System.out.println(d.name+" id is "+d.id+" his age is "+d.age+" is bg "+d.bg);

		

	
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getBg() {
		return bg;
	}

	public void setBg(String bg) {
		this.bg = bg;
	}

}
