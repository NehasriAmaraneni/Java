/*public class All {
    public static void main(String[] args){
        byte age=18;
        short year=2026;
        int fee=160000;
        long population=98789654623178L;
        float height=5.6f;
        double pi=3.141591789;
        char grade='A';
        boolean passed = true;
        System.out.println(age);
        System.out.println(year);
        System.out.println(fee);
        System.out.println(population);
        System.out.println(grade);
        System.out.println(pi);
        System.out.println(height);
        System.out.println(passed);

    }*/
    /*public class All{
        public static void main(String[]args){
            String name="Neha Chowdary";
            int age = 18;
            long roll = 20044L;
            double per = 98.457986;
            char grade = 'A';
            boolean passed =true;
            System.out.println("Student Name:" + name);
            System.out.println("Student Age:" + age);
            System.out.println("Student Roll Number:" + roll);
            System.out.println("Student percentage:" + per);
            System.out.println("Student Grade:" + grade);
            System.out.println("Student Passed:" + passed);
            System.out.println("The details  received successfully!");


        }


        }
       class Employee{
         String name="Neha Chowdary";
            int id = 20044;
            long salary = 160000;
       }       
            public class All{
        public static void main(String[]args){
           Employee E1 = new Employee();
            
            System.out.println("The Employee Details:");
            System.out.println("Employee Name:" + E1.name);
            System.out.println("Employee id:" +E1. id);
            System.out.println("Employee Salary:" + E1.salary);
           
        }
    }
   public class All{
    public static void main(String[]args){
        int Salary = 50000;
    if(Salary >= 70000){
        System.out.println("Experienced Employee");
    }
    else{
        System.out.println("Fresher");
    }


    }

    }
   public class All{
    public static void main(String[]args){
        int marks = 72;
        if(marks >= 90){
            System.out.println("Grade A");
        }else if(marks >= 80 && marks < 90){
            System.out.println("Grade B");

        }else if(marks >=  70 && marks < 80){
            System.out.println("Grade c");
        }else{
            
            System.out.println("Fail");
        }
    }
   }

public class All{
    public static void main(String[]args){
       int day =4;
        switch(day){
            case 1: 
                  System.out.println("Monday");
                  break;
            case 2:
             System.out.println("Tueday");
             break;
             case 3: 
                  System.out.println("Wednesday");
                  break;
             case 4: 
                  System.out.println("Thursday");
                  break; 
            case 5: 
                  System.out.println("Friday");
                  break;
            case 6: 
                  System.out.println("Saturday");
                  break;
            case 7: 
                  System.out.println("Sunday");
                  break;
            default:
                System.out.println("Invalid number");
        }

        }
    }

 public class All{
     public static void main(String[]args){
         int a = 30;
         int b = 40;
         int c = 60;
      if(a > b){
         if(a>c){
             System.out.println("The greatest number is a = " + a);

         }
      }
      if (b>a){
         if(b>c){
            System.out.println("The greatest number is b = " + b);
         }
      }
      if(c>a)
         if(c>b){
         System.out.println("The greatest number is c = " + c);
      }
     }
 }
public class All{
    public static void main(String[]args){
        int age = 20;
        boolean haslicense = true;
        if(age>= 18){
            if(haslicense){
                System.out.println("Can Drive");
            }
        }
    }
}
public class All{
    public static void main(String[] args){
        String[] Cars = {"BMW", "Thar", "Fortuner", "Volva", "Lamborgini"};
        for (int i = Cars.length - 1; i >= 0; i--){
            System.out.println("Element at index " + i + " = " + Cars[i]);
        }
    }
}
public class All{
    public static void main(String[]args){
        int [][] numbers = {
            {11, 22, 33},
            {44, 55, 66},
            {77, 88, 99}
        };
        for (int i = 0; i < numbers.length; i++){
            for(int j = numbers.length - 1; j >=0; j--){
                System.out.print( numbers[i][j] + " ");
            }// If we change i then we reverse row
            // If we change j then we reverse column
        System.out.println();
        }
    }
}
public class All{
    public static void main(String[]args){
        String[] students={"Neha", "Shiva", "Kushal", "Vinutha", "Suguna" }; 
        int[] marks = {92,98,84,86,89};
        for(int i=0; i<students.length && i < marks.length; i++){
            
        System.out.println("The Marks of " + students[i] +" "+  " is: " + marks[i] );
    }
}
}
public class All{
    public static void main(String[]args){
        String[] students = {"Neha","Shiva","Kushal","Vinutha","Suguna" }; 
        int[] marks = {92,98,84,86,89};
        int max = marks[0];
        String top = students[0];
        for (int i=0; i<students.length;i++){
            
           System.out.println("The marks of " + " "+ students[i] + " is : " + marks[i]);
              if(marks[i]>max){
                max = marks[i];
                top = students[i];
            }}
            
System.out.println("Highest Score = " + max);
System.out.println("Topper = " + top);
System.out.println("Highest score of " + " "+ top + " is : " + max);
               }
    }
   public class All{
    public static void main(String[]args){
        int[] sales = {1200, 1400, 1500, 1600, 1800};
        for(int i = 0;i<sales.length;i++){
            System.out.println("The sales of month " + " "+ i +" is : " + sales[i]);        }
    }
   }
   public class All{
    public static void main(String[]args){
        int[] temp = {32, 34, 46, 44, 32,38,44};
        for(int i = 0;i<temp.length;i++){
             System.out.println("The temperature on day " + i +" is: " + temp[i]+"C");       
        }

        }
   
    }
   public class All{
    public static void main(String[]args){
        int[][] cricket = {
            {10,20,30,40,50},
            {30,60,90,58,70}
        };
        for(int i=0;i<cricket.length;i++){
            System.out.print("Series " + i + " : ");
            for(int j=0;j<cricket[i].length;j++){
                System.out.print( cricket[i][j] + " ");
            }
        
        System.out.println( );
        }
    }
   }
  //Occurance of exception handling
  public class All{
    public static void main(String[]args){
  
  int a = 20;
  int b = 0;
  System.out.println(a / b);}
  } 
  //Before exception 
 public class All{
    public static void main(String[]args){
        System.out.println("Program Started");
        int result = 10/0;
        System.out.println(result);
        System.out.println("Program ended");

 }  
}
 public class All{
    public static void main(String[]args){
        System.out.println("Program Started");
        try{
            int result = 10/0;
        System.out.println(result);
            
        }

        catch(ArithmeticException e){
            System.out.println("Cannot divide by zero");
        }
        System.out.println("Program ended");
    }
}
import java.io.FileReader;
import java.io.FileNotFoundException;
public class All{
    public static void main(String[]args){
        try{
            FileReader file = new FileReader("Student.txt");
             } 
             catch(FileNotFoundException e){
                System.out.println("File Not Found");

             }  
             System.out.println("program ended");
                      }
}*/

import java.sql.SQLException;

public class All{
    public static void main(String[]args){
        try{

        }
        catch(SQLException e){
             System.out.println("SQL Exception occured!");
              System.out.println(e.getMessage());



        }

        }

}



              