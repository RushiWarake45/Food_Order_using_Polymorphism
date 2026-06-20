package items;


    public class Pizza extends Food{

        int quantity;
        public Pizza(String name,int quantity){
            super(name);
            this.quantity=quantity;
        }

        public double calculatePrice(){
            return quantity*250;
        }
    }

