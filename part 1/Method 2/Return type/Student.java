class Student
{
public static void details()
 {
 String name="Himanshu";
 int id=2345;
 int pnrno=12;
 System.out.println(name);
 System.out.println(id);
 System.out.println(pnrno);
 }
public static void subjects()
 {
 String subject1="Hindi";
 String subject2="English";
 String subject3="History";
 String subject4="Geography";

 System.out.println(subject1);
 System.out.println(subject2);
 System.out.println(subject3);
 System.out.println(subject4);
 }
public static void marks()
 {
 int subject1=79;
 int subject2=88;
 int subject3=59;
 int subject4=74;
 System.out.println(subject1);
 System.out.println(subject2);
 System.out.println(subject3);
 System.out.println(subject1);
 }

void personalDetail(String fathername, String mothername)
 {
 System.out.println(fathername);
 System.out.println(mothername);
 }
public static void main(String[] args)
 {
 details();
 subjects();
 marks();

 Student s=new Student();
 s.personalDetail("Radharaman", "Kishoriju");
 System.out.println(s);
 }
}