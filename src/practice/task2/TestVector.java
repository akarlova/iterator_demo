package practice.task2;

public class TestVector {
    public static void main(String[] args) {

        Vector vector1 = new Vector(new double[]{1,2,3});
        System.out.println("vector1: " + vector1);
        System.out.println("norm = " + vector1.norm());

        Vector vector2 = new Vector(vector1);
        vector2.setElement(1,15);
        System.out.println("vector2: " + vector2);
        System.out.println("norm = " + vector2.norm());
        System.out.println("Елемент 1 vector1 без змiн = " + vector1.getElement(1));
    }
}
