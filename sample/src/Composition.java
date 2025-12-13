class employee {
    static String companyName = "BridgeLabzs pvt";
    String name;
    int id;
    double salary;
    Address referenceAddress;
    employee(int id, String name, double salary, Address referenceAddress) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.referenceAddress = referenceAddress;
    }

    static Address officeAddress = new Address(546636, "potheri", "chennai", "chennai" );
}

class Address {
    String areaName;
    String city;
    int doorNo;
    String dist;

    Address(int doorNo, String areaName, String city, String dist) {
        this.doorNo = doorNo;
        this.areaName = areaName;
        this.city = city;
        this.dist = dist;
    }
}



public class Composition {
    public static void main(String[] args) {
        System.out.println("*************************");
        System.out.println("company name = " + employee.companyName);
        System.out.println("company addrress ...........");
        System.out.println("company address: " + employee.officeAddress.areaName);
        System.out.println("company city: " + employee.officeAddress.city);
        System.out.println("company door: " + employee.officeAddress.doorNo );
        System.out.println("company dist: " + employee.officeAddress.dist);
        System.out.println("*************************");

        employee e1 = new employee(2345, "janith", 30000.00, (new Address(67889, "mm nagar", "chennai", "chennai")));
        System.out.println("employee e1 empId: " + e1.id);
        System.out.println("employee e1: " + e1.name);
        System.out.println("employee e1 salary: " + e1.salary);
        System.out.println("employee e1 reference: " + e1.referenceAddress.areaName);
        System.out.println("employee e1 referenceAddress: " + e1.referenceAddress.city);
        System.out.println("employee e1 referenceAddress: " + e1.referenceAddress.doorNo);
        System.out.println("employee e1 referenceAddress: " + e1.referenceAddress.dist);
        System.out.println("*************************");
        employee e2 =  new employee(4567, "kumar", 9600.00, (new Address(8989, "guduvanchery", "chennai", "chennai")));
        System.out.println("employee e2 empId: " + e2.id);
        System.out.println("employee e2: " + e2.name);
        System.out.println("employee e2 salary: " + e2.salary);
        System.out.println("employee e2 reference: " + e2.referenceAddress.areaName);
        System.out.println("employee e2 referenceAddress: " + e2.referenceAddress.city);
        System.out.println("employee e2 referenceAddress: " + e2.referenceAddress.doorNo);
        System.out.println("employee e2 referenceAddress: " + e2.referenceAddress.dist);
        System.out.println("*************************");
    }

}
