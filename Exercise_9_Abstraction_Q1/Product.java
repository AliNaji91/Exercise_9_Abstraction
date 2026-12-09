package Exercise_9_Abstraction_Q1;

abstract class Product {
    private String name;
    private double price;
    private final double dis= 0.10;
    public Product(){

    }

    public Product(String name,double price){
        this.name=name;
        this.price=price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getDis() {
        return dis;
    }

    public abstract double getDiscount(double discount);
}
