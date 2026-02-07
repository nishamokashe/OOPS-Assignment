package com.accessmodifiers.ram;

public class TestAcess {
	public static void main(String args[]) {
        Student s = new Student();
        
        System.out.println(s.studentName); // He chalel (Public)
        
//         System.out.println(s.mobileNumber); /*Exception in thread "main" java.lang.Error: Unresolved compilation problem: 
//	                                             The field Student.mobileNumber is not visible*/(Private -Present in student class)
//        
//        // Karan ha dusra class aahe.    
        
	}
	
}
