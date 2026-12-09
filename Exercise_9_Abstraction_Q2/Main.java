package Exercise_9_Abstraction_Q2;

public class Main {
    public static void main(String[] args){
        MovablePoint m1 = new MovablePoint(10,10,5,5);
        m1.point();
        m1.moveUp();
        m1.moveRight();
        m1.moveUp();
        m1.point();
        m1.moveDown();
        m1.moveLeft();
        m1.point();
    }
}
