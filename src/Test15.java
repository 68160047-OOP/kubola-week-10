public class Test15 {
	public static void main(String[] args) {
		Employee15 e1 = new Employee15();
		Customer15 c1 = new Customer15();
		Fullname15 f1 = new Fullname15();
		Fullname15 f2 = new Fullname15();
		
		f1.firstname = "Jane";
		f1.lastname = "Smith";
		
		f2.firstname = "Robert";
		f2.lastname = "Peterson";
		
		e1.id = 111;
		e1.name = f2;
		e1.salary = 20000;
		
		c1.id = 101;
		c1.name = f1;
		c1.tel = "0879208767";
		
		c1.display();
		e1.display();
	}
}

