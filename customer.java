class flipkart {
    void shoes()
    {
        System.out.println("Puma shoes");
    }
    
}
class ekart {
    static void orders(flipkart b)
    {
        b.shoes();
    }
    
}
class customer {
    public static void main(String[] args) {
        flipkart f= new flipkart();
        ekart.orders(f);

    }

    
}