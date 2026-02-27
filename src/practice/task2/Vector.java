package practice.task2;

import java.util.Arrays;

public class Vector {

    private double[] coords;

    public Vector(double[] coords) {
        this.coords = coords.clone();
    }
    public Vector(Vector v) {
        this(v.coords);
    }

    public double getElement(int index) {
        return coords[index];
    }

    public void setElement(int index, double value) {
       coords[index] = value;
    }

    //обчислення довжини (норми) вектора
    // ‖v‖ = √(x₁² + x₂² + … + xₙ²)
    public double norm() {
        double sum = 0;
        for(double c : coords) {
            sum += c * c;
        }
        return Math.sqrt(sum);
    }

    @Override
    public String toString() {
        return "Vector{" +
                "coords=" + Arrays.toString(coords) +
                '}';
    }
}
