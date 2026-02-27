package practice.task6;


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
        for (double c : coords) {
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

    // ITERATORS IMPLEMENTATION

    //Inner Class Iterator

    public MyIterator<Double> getInnerIterator() {
        return new InnerVectorIterator();
    }

    private class InnerVectorIterator implements MyIterator<Double> {
        private int currentIndex = 0;

        @Override
        public boolean hasNext() {
            return currentIndex < coords.length;
        }

        @Override
        public Double next() {
            return coords[currentIndex++];
        }
    }

    //Anonymous Inner Class Iterator

    public MyIterator<Double> getAnonymousIterator() {
        return new MyIterator<Double>() {
            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return currentIndex < coords.length;
            }

            @Override
            public Double next() {
                return coords[currentIndex++];
            }
        };
    }
//Local Inner Class Iterator
    public MyIterator<Double> getLocalIterator() {
        class LocalvectorIterator implements MyIterator<Double> {
            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return currentIndex < coords.length;
            }

            @Override
            public Double next() {
                return coords[currentIndex++];
            }
        }
        return new LocalvectorIterator();
    }
}
