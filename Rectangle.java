
abstract class Shape {
    double dim1, dim2;

    void setData(double d1, double d2) {
        dim1 = d1;
        dim2 = d2;
    }

    abstract void computeArea(); // Abstract method
}

// Derived Class for Triangle
class Triangle extends Shape {
    void computeArea() {
        System.out.println("Area of Triangle: " + (0.5 * dim1 * dim2));
    }
}

// Derived Class for Rectangle
class Rectangle extends Shape {
    void computeArea() {
        System.out.println("Area of Rectangle: " + (dim1 * dim2));
    }



    public static void main(String[] args) {
        Shape s;

        s = new Triangle();
        s.setData(10, 5);  // Base and Height
        s.computeArea();

        s = new Rectangle();
        s.setData(10, 5);  // Length and Width
        s.computeArea();
    }
}