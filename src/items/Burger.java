package items;

public class Burger extends Food{

    int quantity;
    public Burger(String name,int quantity){
        super(name);
        this.quantity=quantity;
    }

    public double calculatePrice(){
        return quantity*200;
    }
}
