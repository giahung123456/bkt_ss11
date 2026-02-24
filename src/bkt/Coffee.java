package bkt;

public class Coffee extends Drink {
    private boolean hasMilk;

    public Coffee(String id, String name, double price, boolean hasMilk) {
        super(id, name, price);
        this.hasMilk = hasMilk;
    }

    @Override
    double calculatePrice() {
        if(hasMilk) {
           return price = price +5000;
        }else {
            return price = price;
        }
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        if(hasMilk) {
            System.out.println("Có sữa");
        }else {
            System.out.println("Đen đá");
        }
    }
}
