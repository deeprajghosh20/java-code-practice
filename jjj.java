public class jjj {

    public static void main(String[]args)
    {
        grandfather gf= new grandfather();
        gf.land();
        int b=gf.a;
        System.out.println(b);
        father f=new father();
        f.house();
        f.land();
        son3 s3= new son3();
        s3.house();
        s3.land();
        s3.bike();
        son4 s4= new son4();
        s4.house();
        s4.land();
        s4.car();

    }
    
    
}
class grandfather
{
    int a=10;
    void land()
    {
        System.out.println("Dadaji ka kheth");
    }
}
class father extends grandfather
{
    void house()
    {
        System.out.println("Papa ka ghar");
    }
}
class son3 extends father
{
    
        void bike()
        {
            System.out.println("Beta ka bike");
        }   
}
class son4 extends father
{
    void car()
    {
        System.out.println("Beta ka car");
    }
}