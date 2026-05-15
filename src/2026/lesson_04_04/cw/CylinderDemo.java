
class Cylinder {
    
    private double height;
    private double radius;
    public final static double PI = 3.14;
    static int count = 0;

    Cylinder(double height, double radius) {
        setHeight(height);
        setRadius(radius);
        count++;
    }

    Cylinder() {
        this(1, 1);
    }

    Cylinder(double size) {
        this(size, size);
    }

    void printInfo() {
        System.out.println("Height: " + getHeight());
        System.out.println("Radius: " + getRadius());
    }

    public void setHeight(double height) {
        if (height < 0) height = 0;
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setRadius(double radius) {
        if (radius < 0) radius = 0;
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double volume() {
        return (PI * radius * radius * height);
    }

    public double sideArea() {
        return (2 * PI * radius * height);
    }

    public double area() {
        return (sideArea() + 2 * PI * radius * radius);
    }

    static public Cylinder secondMinVolume(Cylinder[] c) {

        int minIndex = 0;
        
        for (int i = 1; i < c.length; i++) {
            if (c[i].volume() < c[minIndex].volume()) minIndex = i;
        }

        int secondMinIndex = (minIndex == 0) ? 1 : 0;

        for (int i = 1; i < c.length; i++) {
            if (i == minIndex) continue;
            if (c[i].volume() < c[secondMinIndex].volume()) secondMinIndex = i;
        }

        return c[secondMinIndex];
    }
}

class CylinderDemo {
    public static void main(String[] args) {

        Cylinder c1 = new Cylinder(4, 10);
        Cylinder c2 = new Cylinder(4, 10);
        Cylinder c3 = new Cylinder(2, 5);
        Cylinder c4 = new Cylinder(6, 3);
        Cylinder c5 = new Cylinder(1, 1);

         Cylinder[] cylinders = {c1, c2, c3, c4, c5};

        for (int i = 0; i < cylinders.length; i++) {
            System.out.println(cylinders[i].volume());
        }

        Cylinder result = Cylinder.secondMinVolume(cylinders);
        System.out.println(result.volume());
    }
}
