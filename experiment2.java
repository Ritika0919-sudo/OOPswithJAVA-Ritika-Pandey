class AreaCalculator {

    private static final double CONST_PI = 3.14;

    public float Area(float sideLength) {          // square area
        float result = sideLength * sideLength;
        return result;
    }

    public float Area(float length, float breadth) {   // rectangle area
        return length * breadth;
    }

    public double Area(double radius) {             // circle area
        double calculatedArea = CONST_PI * radius * radius;
        return calculatedArea;
    }

    public void printAreas() {
        float sq = Area(5f);
        float rect = Area(10f, 5f);
        double circ = Area(3.0);

        System.out.println("Square : " + sq);
        System.out.println("Rectangle : " + rect);
        System.out.printf("Circle : %.2f%n", circ);
    }
}

public class experiment2 {
    public static void main(String[] args) {
        AreaCalculator obj = new AreaCalculator();
        obj.printAreas();
    }
}