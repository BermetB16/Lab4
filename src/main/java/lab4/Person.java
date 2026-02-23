package lab4;

public class Person {
    private String name;
    public String getName() {
        return name;
    }

    public void setName(String newName){
        if (newName != null && !newName.isEmpty()) {

            this.name = newName;
        } else {
            System.out.println("This name is not correct");
        }
    }
}
