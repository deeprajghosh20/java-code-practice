public class prog1 {
   static void area1()
   {
    int b=5;
    int h=3;
    double g=0.5*b*h;
    System.out.println(g);
   }
   static void area2(int b,int h)
   {
    double g=0.5*b*h;
    System.out.println(g);
   }
    static double area3()
    {
        int b=5;
        int h=3;
        double g=0.5*b*h;
        return g;
    }
     static double area4(int b, int h)
     {
        double g=0.5*b*h;
        return g;
     }
     public static void main(String[] args) {
        area1();
        area2(4,8);
        area3();
        area4(7,9);
     }
}

