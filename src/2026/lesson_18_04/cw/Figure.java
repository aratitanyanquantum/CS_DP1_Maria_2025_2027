
public class Figure{

    private double dim1;
    final static double PI = 3.14;

    double getDim1(){
        return dim1;
    }

    void setDim1(double dim1){
        if(dim1 < 0) dim1 = 0;
        this.dim1 = dim1;
    }

    public Figure(double dim1){
        setDim1(dim1);
    }

    public double area(){
        return 0;
    }

    public double perimeter() {
        return 0;
    }
}

class Rectangle extends Figure{

    private double dim2;

    public Rectangle(double dim1, double dim2){
        super(dim1);
        setDim2(dim2);
    }

    double getDim2(){
        return dim2;
    }

    void setDim2(double dim2){
        if(dim2 < 0) dim2 = 0;
        this.dim2 = dim2;
    }

    @Override
    public double area(){
        return getDim1() * getDim2();
    }

    @Override
    public double perimeter() {
        return 2 * (getDim1() + getDim2());
    }
}

class Triangle extends Figure{

    private double dim2;
    private double dim3;

    public Triangle(double dim1, double dim2, double dim3){
        super(dim1);
        setDim2(dim2);
        setDim3(dim3);
    }

    double getDim2(){
        return dim2;
    }

    void setDim2(double dim2){
        if(dim2 < 0) dim2 = 0;
        this.dim2 = dim2;
    }

    double getDim3(){
        return dim3;
    }

    void setDim3(double dim3){
        if(dim3 < 0) dim3 = 0;
        this.dim3 = dim3;
    }

    @Override
    public double perimeter() {
        return getDim1() + getDim2() + getDim3();
    }

    @Override
    public double area(){
        double p = this.perimeter() / 2;
        return (Math.sqrt(p * (p - getDim1()) * (p - getDim2()) * (p - getDim3())));
    }
}

class Circle extends Figure{

    public Circle(double dim1) {
        super(dim1);
    }

    @Override
    public double area(){
        return PI * getDim1() * getDim1();
    }

    @Override
    public double perimeter(){
        return 2 * PI * getDim1();
    }

}
