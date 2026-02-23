package lab4;

public class Class1 {
    private String name;
    private String surname;

    public Class1(String name, String surname){
        this.name = name;
        this.surname = surname;
    }
   public void print(){
        System.out.println("My name is " + name + " " + surname);
    }
}
