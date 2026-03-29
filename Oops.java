class Student {
    private String name;
    private int age;
    private int rollNo;




    /**
     * 
     * Providing getters and setters to show the encapsulation of OOPs.
     * Here we might wonder why to write the methods. One can use public variables and change it.
     * 
     * Thats correct. But when we require certain business logic to be implemented when setting the age, i.e it can be negative.
     * So we can expose these methods to do the manipulation of the instance variables.
     * 
     */


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getRollNo() {
        return rollNo;
    }
    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }
    @Override
    public String toString() {
        return "Student [name=" + name + ", age=" + age + ", rollNo=" + rollNo + "]";
    }    
}




public class Oops {
    

    public static void main(String[] args) {
    


        Student s1 = new Student();
        s1.setAge(12);
        s1.setName("Soumyadipta");
        s1.setRollNo(1);

        System.out.println(s1);
        

    }





}
