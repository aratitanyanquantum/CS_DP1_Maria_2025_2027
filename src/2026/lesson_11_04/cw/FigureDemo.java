
class Stack{

    private int top;
    private int arrayStack[];

    Stack(int top){
        this.top = top;
        this.arrayStack = new int[10];
    }
    public boolean isFull(){
        return (arrayStack.length == top);
    }

    public boolean isEmpty(){
        return(top == -1);
    }

    public void push(int x){
        if(isFull()){
            int [] temp = arrayStack;
            arrayStack = new int[20];
            arrayStack = temp;
        }
        top++;
        arrayStack[top] = x;
    }

    public int pop(){
        if(isEmpty()) return -1;
        top --;
        return arrayStack[top + 1];
    }

    public int peak(){
        return (arrayStack[top]);
    }

    public static void print(int []a){
        for(int i = 0; i < a.length; ++i){
            System.out.println(a[i] + " ");
        }
    }
    public static void main(String args[]){

        Stack s = new Stack(-1);
        s.push(6); s.push(7);  
        print(s.arrayStack);
        //System.out.println(s.pop());

    }
    

}

class Figure{

    private double dim1;
    private double dim2;

    int x = 10;


    double getDim1(){
        return dim1;
    }

    double getDim2(){
        return dim2;
    }

    void setDim1(double dim1){
        if(dim1 < 0) dim1 = 0;
        this.dim1 = dim1;
    }

    void setDim2(double dim2){
        if(dim2 < 0) dim2 = 0;
        this.dim2 = dim2;
    }

    public Figure(double dim1, double dim2){
        setDim1(dim1);
        setDim2(dim2);
    }

    public double area(){
        return dim1 * dim2 * 0.5;
    }

    public static void main(String[] args) {
        
    }

}

class Rectangle extends Figure{
    int x = 67;

    public Rectangle(double dim1, double dim2){
        super(dim1, dim2);
    }

     public void print(){
        System.out.println(x);
        System.out.println(super.x);
    }

    public double area(){
        return getDim1() * getDim2();
    }

    public double perimeter() {
        return 2 * (getDim1() + getDim2());
    }
}

class Triangle extends Figure{

    public Triangle(double dim1, double dim2){
        super(dim1, dim2);
    }

    public double area(){
        return getDim1() * getDim2() * 0.5;
    }


}


public class FigureDemo {
    public static void main(String[] args) {

        Figure f1    = new Figure(6, 7);
        Rectangle r1 = new Rectangle(7, 6);
        Triangle t1  = new Triangle(67, 67);



        Rectangle r2 = new Rectangle(6, 7);
        r1.print();

        
    }
}