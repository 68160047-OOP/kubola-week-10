public class Test14 {
	public static void main(String[] args) {
		Employee14 e1 = new Employee14();
		Customer14 c1 = new Customer14();
		Fullname14 f1 = new Fullname14();
		Fullname14 f2 = new Fullname14();
		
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

