//EMPOLYEE MANAGEMENT SYSTEM   {{COMPLETED}}

import java.util.Scanner;
class Employee{
    String name;long emp_id;int exp;int age;String design;
    //welcome table
    public static void display(){
        System.out.println("--------EMPLOYEE MANAGEMENT-------");
        System.out.println(" 1.build Table");
        System.out.println(" 2.Insert new Entry");
        System.out.println(" 3.Delete Entry ");
        System.out.println(" 4.Search a Record");
        System.out.println(" 5.EXIT");
    }
}

public class EmpManagement {
    public static void main(String[] args) {
        Scanner obj=new  Scanner(System.in);int num=0,max=20;Employee emp[]=new Employee[max];
        while(true){
            Employee.display();
            int input=obj.nextInt();obj.nextLine();
            switch(input){
                //create employee table
                case 1:
                    System.out.println("you can only able to entry upto 20 employee :");
                    System.out.println("Enter number of entry :");
                    num=obj.nextInt();obj.nextLine();
                    if(num>20){
                        System.out.println(" CANNOT ABLE TO CREATE");
                    }
                    else{
                        for(int i=0;i<num;i++){
                            emp[i]=new Employee();
                            System.out.println("enter name : ");
                            emp[i].name=obj.nextLine();
                            System.out.println("enter id : ");
                            emp[i].emp_id=obj.nextInt();obj.nextLine();
                            System.out.println("enter  exp : ");
                            emp[i].exp=obj.nextInt();
                            System.out.println("enter age : ");
                            emp[i].age=obj.nextInt();obj.nextLine();
                            System.out.println("enter design : ");
                            emp[i].design=obj.nextLine();
                         }    
                    }
                    break;
                //insert employee
                case 2:
                    if(num>max){
                        System.out.println("TABLE FULL");
                    }
                    else{
                        int i=num;
                        num++;
                         System.out.println("Enter detials  ");
                            emp[i]=new Employee();
                            System.out.println("enter name : ");
                            emp[i].name=obj.nextLine();
                            System.out.println("enter id : ");
                            emp[i].emp_id=obj.nextInt();obj.nextLine();
                            System.out.println("enter exp : ");
                            emp[i].exp=obj.nextInt();
                            System.out.println("enter age : ");
                            emp[i].age=obj.nextInt();obj.nextLine();
                            System.out.println("enter design : ");
                            emp[i].design=obj.nextLine();
                         }
                    break;
                //delete employee by employee id
                case 3:
                    System.out.println("Enter ID to delete ");
                    int del=obj.nextInt();
                    for(int i=0;i<num;i++){
                        if(emp[i].emp_id==del){
                          
                            for(int j=i;j<num-1;j++){
                                emp[j]=emp[j+1];
                            }
                        }     
                    }
                    num--;
                    break;
                //search employee by id
                case 4:
                    System.out.println("Enter emp_id to search ");
                    int ser=obj.nextInt();
                    for(int i=0;i<num;i++){
                        if(emp[i].emp_id==ser){
                            System.out.println("NAME :"+emp[i].name+"\nid :"+emp[i].emp_id
                            +"\nExp :"+emp[i].exp+"\nAge :"+emp[i].age+"\nDesing :"+emp[i].design);
                        }
                        else{
                            System.out.println("NOT FOUND");
                        }
                    }
                    break;
                //Exit the program
                case 5:
                    System.out.println("-------EXITED SUCCESSFULLY--------");
                    obj.close();
                    System.exit(0);
                //Execute when invalid input
                default :
                    System.out.println("INVALID INPUT");
                    break;
            }
         }          
    }
}