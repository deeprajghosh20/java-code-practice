public class UpDown {
    public static void main(String[] args) {
        Puma p= new HarshShop();
        p.shoes();
        HarshShop h= (HarshShop) p;
        h.shoes();
        h.garments();

    }
}
class Puma
{
    void shoes()
    {
        System.out.println("Puma shoes");
    }
}
class HarshShop extends Puma{
    void garments()
    {
        System.out.println("Harsh ka jangiya");
    }
}

