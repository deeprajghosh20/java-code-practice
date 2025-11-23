public class empdet {

    String name;
    int id;
    double salary;

    empdet(String name,int id,double salary)
    {
        this.name=name;
        this.id=id;
        this.salary=salary;
    }

    public static void main(String[] args) {
        empdet e1=new empdet("Rohan", 101, 30000.56);
    }
    
}
