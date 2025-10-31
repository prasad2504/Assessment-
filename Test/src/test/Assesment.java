package test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Assesment {

	public static void main(String[] args)  {
		
		try {
		
		Student s1 = new Student(1,"prasad",95.20,"1234567895" , "prasad@gmail.com" , 23);
		Student s2 = new Student(2,"yash",85.20,"9876543210" , "yash@gmail.com" , 24);
		Student s3 = new Student(3,"suraj",75.20,"6589741230" , "suraj@gmail.com" , 33);
		Student s4 = new Student(4,"ketaki",65.20,"7894561230" , "ketaki@gmail.com" , 22);
		Student s5 = new Student(5,"tejas",55.20,"8974563210" , "tejas@gmail.com" , 21);
		Student s6 = new Student(6,"anand",45.20,"8879456123" , "anand@gmail.com" , 20);
		Student s7 = new Student(7,"arnav",35.20,"9977556644" , "arnav@gmail.com" , 25);
		Student s8 = new Student(8,"ajit",25.20,"8574962130" , "ajit@gmail.com" , 26);
		
		List<Student> grp1 = Arrays.asList(s1);
		List<Student> grp2 = Arrays.asList(s2,s3);
		List<Student> grp3 = Arrays.asList(s4);
		List<Student> grp4 = Arrays.asList(s5,s6);
		List<Student> grp5 = Arrays.asList(s7,s8); 

		
		List<List<Student>> AllStudents = Arrays.asList(grp1,grp2,grp3,grp4,grp5);
		
		
		Map<String , Double> result = Todo.converter(AllStudents);
		System.out.println(result);
	}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		
	}
}
