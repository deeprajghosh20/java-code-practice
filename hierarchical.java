public class hierarchical {
    public static void main(String[] args) {
        father f= new father();
        f.house();
        son1 s= new son1();
        s.house();
        s.bike();
        son2 ss= new son2();
        ss.house();
        ss.car();
    }
}

class father{
    void house()
    {
        System.out.println("Papa ka ghar");
    }
}

class son1 extends father
{
    void bike()
    {
        System.out.println("Beta ka bike");
    }
}

class son2 extends father{
    void car()
    {
        System.out.println("Beta ka car");
    }
}