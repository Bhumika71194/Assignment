package part5_encapsulation;

class Person {
    private String name;
    private int age;
    private String email;
    private double salary;

    public Person(String name, int age, String email, double salary) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public double getSalary() {
        return salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if(age >= 0 && age <= 120 ) {
            this.age = age;
        }
        else {
            System.out.println("Error: Age must be between 0 and 120.");
        }
    }

    public void setEmail(String email) {
        if(email != null && email.contains("@")) {
            this.email = email;
        }
        else{
            System.out.println("Error: Email must contain an '@' symbol");
        }
    }

    public void setSalary(double salary) {
        if(salary >= 0) {
            this.salary = salary;
        }
        else{
            System.out.println("Error: Salary cannot be negative.");
        }
    }
}

public class PersonMain {
    static void main(String[] args) {
        Person p1 = new Person("Ram",30,"ram@gmail.com",50000.0);

        System.out.println("Age: "+p1.getAge()+" Salary: "+p1.getSalary()+" email: "+p1.getEmail());
        System.out.println("-------Testing Invalid Update--------");
        p1.setAge(-5);
        p1.setSalary(-1000.0);
        p1.setEmail("notvalid");

        System.out.println();
        System.out.println("----------Final Values------------");
        System.out.println("Age: "+p1.getAge());
        System.out.println("Salary: "+p1.getSalary());
        System.out.println("Email: "+p1.getEmail());
    }
}