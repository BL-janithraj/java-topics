package Core_Java;

class JavaBean {
    private int id;
    private String name;
    private double salary;
    public JavaBean() {}
    public void setId (int id) {
     this.id = id;
    }
    public int getId() {
        return id;
    }
    public void setName (String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setSalary (double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }
}

public class JavaBeansPrograms {
    public static void main(String[] args) {
        JavaBean j1 = new JavaBean();
        j1.setId(1236654);
        j1.setName("janithraj");
        j1.setSalary(30000);
        System.out.println(j1.getId());
        System.out.println(j1.getName());
        System.out.println(j1.getSalary());

    }
}
