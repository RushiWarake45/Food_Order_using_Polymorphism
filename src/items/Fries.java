package items;

public class Fries extends Food{

    int quantity;
    public Fries(String name,int quantity){
        super(name);
        this.quantity=quantity;
    }

    public double calculatePrice(){
        return quantity*150;
    }
}
