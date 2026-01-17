package com.dataJpa02;

import java.lang.foreign.Linker.Option;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import com.dataJpa02.entity.Employee;
import com.dataJpa02.repository.empRepository;

@SpringBootApplication
public class DataJpa02Application implements CommandLineRunner
{

	public static void main(String[] args) {
		SpringApplication.run(DataJpa02Application.class, args);
	}
	@Autowired
	empRepository empRepository;
	@Override
	public void run(String... args) throws Exception 
{
		
		
		
		
//             *Filter*			 
//			Employee emp=new Employee();
//			emp.setGender("male");//first Filter
//			emp.setCity("mumbai");//Second FIlter
//			Example<Employee> of = Example.of(emp);
//            List<Employee>employees = empRepository.findAll(of); 
//            for(Employee em:employees)
//            {
//            	System.out.println(em);
//            }
   
//                 *Sorting*
//		Sort by = Sort.by("name");
//		List<Employee> employee = empRepository.findAll(by);
//		employee.forEach(i->System.err.println(i));// using java 8 

		
//                * Pagination*
//		int pageno=2;
//		PageRequest of = PageRequest.of(pageno-1, 2);//use the method of pagerequset.of
//		Page<Employee> page = empRepository.findAll(of);//it wiill return the page
//		List<Employee> Employee = page.getContent();//it will return the list of employee
//		for(Employee emp:Employee)
//		{
//			System.out.println(emp);
//		}
		
		
	
		
		
//		Employee emp=new Employee(101,"Nikhil",30000,"Veternary","male", "Vadgaon");
//		Employee emp2=new Employee(102,"Pratik",450000,"Vfx","male", "Pune");
//		Employee emp3=new Employee(103,"Ketan",80000,"mechanical","male", "Banglore");
//		Employee emp4=new Employee(104,"Shivam",100000,"Chairman","male", "Minche");
//		Employee emp5=new Employee(105,"Saurabh",70000,"Photograper","male", "Mumbai");
		
		//empRepository.save(emp);
		//empRepository.saveAll(Arrays.asList(emp,emp2,emp3,emp4,emp5));

		
			
//			Optional<Employee>em=empRepository.findById(103);
//			if(em.isPresent())
//			{
//				System.out.println(em);
//			}
//			else
//			{
//				System.out.println("Employee not Found");
//			}
		
		
		
		//Iterable<Employee>emp1=empRepository.findAll();
//		for(Employee e:emp1)
//		{
//			if(e.getSalary()>50000)
//			{
//				System.out.println(e);
//			}
//			
//		}
		
		
//		if(empRepository.existsById(105))
//		{
//		 System.out.println(empRepository.existsById(105));
//         }
//		else
//		{
//			System.out.println("Employee Not Fond");
//		}
		
//		empRepository.deleteById(104);
		
	}
}
