public class student {

    String name;
    int id;
    char sec;
    int contact;
    String email;
    String father_name;
    String mother_name;
    String native_place;
    String state;

    void inistd(String name,
    int id,
    char sec,
    int contact,
    String email,
    String father_name,
    String mother_name,
    String native_place,
    String state
) 
    {
        this.name =name;
        this.id=id;
        this.sec=sec;
        this.contact=contact;
        this.email=email;
        this.father_name=father_name;
        this.mother_name=mother_name;
        this.native_place=native_place;
        this.state=state;
    }

    void disstd()
    {
        System.out.println("name"+name+"id"+id+"sec"+sec+"contact"+contact+"email"+email+"father"+father_name+"mother"+mother_name+"place"+native_place+"state"+state);
    }
    public static void main(String[] args) {
        student s1= new student();
        s1.inistd("Rohan",101,'A',222333,"rohan@gmail.com","ashok","pallabi","malda","bengal");
        s1.disstd();
    }
}
