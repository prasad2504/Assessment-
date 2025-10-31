package test;

import java.util.HashSet;
import java.util.Set;

public class Student {
	
	private static final Set<Integer> dup = new HashSet<>();
	
	
	private int identifier;
	private String name;
	private double percentage;
	private String mobile;
	private String email;
	private int age;
	
	
	public Student(int identifier , String name , double percentage , String mobile ,String email , int age) throws MobileException, EmailException, StudentAlreadyExistsException {
		
		if(dup.contains(identifier)) {
			throw new StudentAlreadyExistsException();
		}else {
			dup.add(identifier);
		}
		
		
		if(mobile.length()!=10) {
			throw new MobileException();
		}
		
		if(!email.endsWith("@gmail.com")) {
			throw new EmailException();
		}
		
		this.identifier=identifier;
		this.name=name;
		this.percentage=percentage;
		this.mobile=mobile;
		this.email=email;
		this.age=age;
	}


	public int getIdentifier() {
		return identifier;
	}


	public void setIdentifier(int identifier) {
		this.identifier = identifier;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public double getPercentage() {
		return percentage;
	}


	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}


	public String getMobile() {
		return mobile;
	}


	public void setMobile(String mobile) {
		this.mobile = mobile;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}
	


	@Override
	public String toString() {
		return "Student [identifier=" + identifier + ", name=" + name + ", percentage=" + percentage + ", mobile="
				+ mobile + ", email=" + email + ", age=" + age + "]";
	}
	
	
	
	

}
