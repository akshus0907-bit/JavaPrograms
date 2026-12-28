package org.techhub.SpringJDBC;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ClientApplication {
	public static void main(String[]args) {
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(DBConfig.class);
		StudentService studService=(StudentService)context.getBean("studService");
		
			do {
				Scanner in=new Scanner(System.in);
				System.out.println("1:Insert \n2.Delete\n3.update\n4.select");
				System.out.println("enter your choice");
				int choice =in.nextInt();
				switch(choice) {
				case 1:
					System.out.println("enter name and percentage of student");
					in.nextLine();
					String name=in.nextLine();
					float per=in.nextFloat();
					Model m1=new Model();
					m1.setName(name);
					m1.setPer(per);
					boolean result=studService.isAddStudent(m1);
					if(result) {
						System.out.println("Student save successfully");
						
					}
					else {
						System.out.println("student not save scussfully");
					}
					break;
					
				case 2:
					System.out.println("enter student id for deleted");
					int studid=in.nextInt();
					boolean r=studService.isDeleteStudent(studid);
					if(r) {
						System.out.println("student deleted sucessfully");
					}
					else {
						System.out.println("student not deleted");
					}
					break;
				case 3:
					in.nextLine();
					System.out.println("enter student name");
					String sname=in.nextLine();
					System.out.println("enter student id");
					int sid=in.nextInt();
					System.out.println("enter student percentage");
					float sper=in.nextFloat();
					Model model=new Model();
					model.setName(sname);
					model.setId(sid);
					model.setPer(sper);
					Model rs=studService.getUpdateStudent(model);
					if(rs!=null) {
						System.out.println("update into of student");
						System.out.println(rs.getId()+"\t"+rs.getName()+"\t"+rs.getPer());
					}
					else {
						System.out.println("student data not found for update");
					}
					break;
				case 4:
					Optional<List<Model>>o=studService.getAllModel();
					if(o.isPresent()) {
						List<Model>list=o.get();
						list.forEach((s)->System.out.println(s.getId()+"\t"+s.getName()+"\t"+s.getPer()));
					}
					else {
						System.out.println("Data not found");
					}
					break;
					
					case 5:
						System.exit(0);
						break;
					
						default:
							System.out.println("wrong choice");
					}

				}while(true);
				
				
			}
	}

