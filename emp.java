public class emp {

    String name;
    int id;
    double salary;

    emp(String name, int id, double salary)
    {
        this.name=name;
        this.id=id;
        this.salary=salary;
    }

    void disdet()
    {
        System.out.println("Employee name"+name+"ID"+id+"Salary"+salary);
    }

    public static void main(String[] args) {
        emp e1= new emp("Rohan", 101, 34000.55);
        e1.disdet();
        emp e2= new emp("Suresh", 202, 34000.88);
        e2.disdet();
    }
}
