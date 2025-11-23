public class mainmethod {
    public static void main(String[] args) {

        rectangle.area1(3, 4);
        rectangle.area2(10,11);
        
        
    }
    
}

class rectangle
{
    final static int pi=3;
    public static void area1(int a,int b)
    {
        int area1=pi*a*b;
        System.out.println(area1);
    }
    public static int area2(int a,int b)
    {
        int area2=pi*a*b;
        System.out.println(area2);
        return area2;
    }
}
