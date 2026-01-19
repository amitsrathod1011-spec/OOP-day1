package com.main;

import com.student.Student;
import com.employee.Employee;
import com.car.Car;
import com.book.Book;
import com.mobile.Mobile;
import com.college.College;
import com.laptop.Laptop;
import com.bank.Bank;
public class Main {
     public static void main(String[] args) {
		Student s = new Student();
		s.rollNo=29;
		s.name="Amit";
		s.marks=80.00;
		
		System.out.println("Student"+s.rollNo+""+s.name+""+s.marks);
	
		
		Employee E= new Employee();
		E.empId=1;
		E.empName="Ram";
		E.salary=2455.0;
		
		System.out.println("Employee"+E.empId+""+E.empName+""+E.salary);
	
		
		Car ecosford=new Car();
		ecosford.brand="ford";
		ecosford.model="top";
		ecosford.price=1200000;
		
		System.out.println("ecosford"+ecosford.brand+""+ecosford.model+""+ecosford.price);
		
		
		Book b1 = new Book();
        b1.bookId = 1;
        b1.title = "Java Basics";
        b1.author = "James";
        
        System.out.println("Books: " + b1.title + " & " + b1.title);
        
        Mobile m = new Mobile();
        m.company = "Samsung";
        m.color = "Black";
        m.cost = 20000;
        
        System.out.println("Mobile: " + m.company);
    
        
        College col = new College();
        col.collegeName = "XYZ College";
        col.city = "Nanded";
        col.rating = 4.5;

        System.out.println("College: " + col.collegeName);
    
        
        Laptop l = new Laptop();
        l.ram = 8;
        l.processor = "Ryzen 5";
        l.price = 55000;

        System.out.println("Laptop: " + l.processor);
      
        
        Bank acc = new Bank();
        acc.accountNumber = 123456789;
        acc.accountHolderName = "Amit";
        acc.balance = 25000;
      
        System.out.println("Account Balance: " + acc.balance);
       
        
	}
}
