package Exercise_9_Abstraction_Q1;

public class Main {
    public static void main(String[] args){
        Book b1 = new Book("JAVA 2",100,"Ali");
        System.out.println("Book name: "+b1.getName());
        System.out.println("Book author: "+b1.getAuthor());
        System.out.println("Book price: "+b1.getPrice());
        double bookAfterDiscount = b1.getPrice()-b1.getDiscount(b1.getPrice());
        System.out.println("Price after discount: "+bookAfterDiscount);

        Movie m1 = new Movie("Matrix",50,"Max");
        System.out.println("Movie name: "+m1.getName());
        System.out.println("Movie director: "+m1.getDirector());
        System.out.println("Movie price: "+m1.getPrice());
        double movieAfterDis = m1.getPrice()- m1.getDiscount(m1.getPrice());
        System.out.println("Price after discount: "+movieAfterDis);

    }
}
