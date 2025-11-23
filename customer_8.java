class customer_8 {
    public static void main(String[] args) {
        Puma p= new Puma();
        one8 o= new one8();
        amazonservice ac=new amazonservice();
        ac.ordershirt(o);
        ac.ordershoe(p); // This line will now execute correctly
    }
}

class Puma{
    void shoe()
    {
        System.out.println("Shoes from puma");
    }
}

class one8{
    void shirt()
    {
        System.out.println("shirt from one8");
    }
}

class amazonservice
{
    void ordershoe(Puma p)
    {
        p.shoe(); // FIX APPLIED HERE
    }
    void ordershirt(one8 o)
    {
        o.shirt();
    }
}
