package Exercise_9_Abstraction_Q1;

import Week3Day4.Bank;

public class Book extends Product{
    private String author;

    public Book(){

    }
    public Book(String name,double price , String author){
        super(name, price);
        this.author=author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public double getDiscount(double discount) {
        return discount = getPrice()*getDis();
    }

}
