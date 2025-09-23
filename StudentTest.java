class Student {
    private String name;
    private int rollNo;
    private double percentage;

 public String getName() { 
    return name;
 }

 public void setName(String name) {
    this.name = name;
 }

  public int getRollNo() { 
    return rollNo;
 }

 public void SetRollNo(int rollNo) {
    this.rollNo = rollNo;
 }

  public double getPercentage() { 
    return percentage;
 }

 public void setPercentage(double percentage) {
    this.percentage = percentage;
 }
}
public class StudentTest{
   public static void main(String[] args){
   Student s1 = new Student();
   s1.setName("sahil");
   s1.SetRollNo( 43);
   s1.setPercentage(76.5);

   System.out.println("Student Details");
   System.out.println("Name :"+s1.getName());
   System.out.println("RollNo :"+s1.getRollNo());
   System.out.println("Percentage :"+s1.getPercentage()+"%");
}
}

