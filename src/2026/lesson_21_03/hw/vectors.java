
class Point{

    //1.1

    double x;
    double y;

    Point(double x, double y){
        this.x = x;
        this.y = y;
    }

    Point(Point z){
        this.x = z.x;
        this.y = z.y;
    }


    void printPoint(){
        System.out.println(x + " " + y);
    }

    void printEqual(Point z){
        boolean equal = x == z.x && y == z.y;
        if(equal) System.out.println("Equal");
        else System.out.println("Not equal");
    }

    //1.2

    int quarterPrint(){

        if(x > 0 && y > 0) return 1;
        if(x < 0 && y > 0) return 2;
        if(x < 0 && y < 0) return 3;
        return 4;
    }

    static double distancePoint(Point a, Point b){
        return(Math.sqrt((a.x - b.x) * (a.x - b.x) + (a.y - b.y) * (a.y - b.y)));
    }

    //1.3

    Point bigPoint(){
        double bigX = 4 * x;
        double bigY = 4 * y;
        Point bigPoint = new Point(bigX, bigY);
        return (bigPoint);
    }

    //1.4

    Point min(Point[] d){
        Point zero = new Point(0, 0);
        Point min = d[0];
        for(int i = 0; i < d.length; ++i){
            if (Math.abs(distancePoint(zero, d[i])) < Math.abs(distancePoint(zero, min)))
            min = d[i];
        }
        return min;
    }

    //1.5

    boolean sameLineX(Point z){
        return (x == z.x);
    }

    boolean sameLineY(Point z){
        return (y == z.y);
    }

    //1.6

    static boolean isTriangle(Point a, Point b, Point c){
        return(distancePoint(a, b) < distancePoint(b, c) + distancePoint(a, c) &&
                  distancePoint(b, c) < distancePoint(a, b) + distancePoint(a, c) &&
                    distancePoint(a, c) < distancePoint(a, b) + distancePoint(c, b));
    }

    //1.7

    double area(Point a, Point b, Point c){
        double p = (distancePoint(a, b) + distancePoint(b, c) + distancePoint(a, c)) / 2;
        return Math.sqrt(p * (p - distancePoint(a, b)) * (p - distancePoint(a, c)) * (p - distancePoint(b, c)));
    }

    //1.8

    Point midPoint(Point z){
        Point a = new Point((x + z.x) / 2, (y + z.y) / 2);
        return a;
    }

    //1.9
    

    boolean isInsideCircle(Point a, Point O, double radius){
        return (distancePoint(O, a) <= radius);
    }    

    double slope(Point a, Point b){
        return ((a.y - b.y) / (a.x - b.x)); 
    }

    public static void main(String args[]){


        //1.1

        Point point1 = new Point(6, 7);
        Point point2 = new Point(-6, -7);
        Point point3 = new Point(6, -7);
        Point point4 = new Point(-6, -7);
        Point point5 = new Point(67, 67);
        

       //1.2

        //System.out.println(point2.quarterPrint());
        //System.out.println(point1.distancePoint(point2));

        //1.3

        //point1 = point1.bigPoint();
        //point1.printPoint();

        //1.4

        Point arr[] = new Point[5];

        arr[0] = point1;
        arr[1] = point2;
        arr[2] = point3;
        arr[3] = point4;
        arr[4] = point5;

       //(point1.min(arr, point1)).printPoint();

       //1.10

      //System.out.println(point1.countSameLine(arr));



    }
}

class Vector{

    //2.1
    Point start;
    Point end;

    Vector(Point start, Point end){
        this.start = start;
        this.end = end;
    }

    void printVector(){
        start.printPoint();
        System.out.println();
        end.printPoint();
    }

    //2.2
    double vectorLength(){
        return(Point.distancePoint(start, end));
    }

    //2.3
    boolean parallel(Vector b){
        return(start.slope(start, end) == b.start.slope(b.start, b.end));
    }

    //2.4
    Point vectorCoords(){
        double X = end.x - start.x;
        double Y = end.y - start.y;
        Point vectorCoords = new Point(X, Y);
        return(vectorCoords);
    }

    double product(Vector a, Vector b){
        return((a.vectorCoords().x * b.vectorCoords().x) + (a.vectorCoords().y * b.vectorCoords().y));
    }

    //2.5
    double angle(Vector a, Vector b){
        return(Math.acos(product(a, b) / (a.vectorLength() * b.vectorLength())));
    }

    //2.6
    Vector sum(Vector b){
        double x = vectorCoords().x + b.vectorCoords().x;
        double y = vectorCoords().y + b.vectorCoords().y;
        Point finalPoint = new Point(x, y);
        Point zero = new Point(0, 0); //hamozvac chem chista te che cz vector chenq ancel :(
        Vector sum = new Vector(zero, finalPoint);
        return(sum);
    }

    //2.7
    void maxLength(Vector[]v){
        Vector max = v[0];

        for(int i = 0; i < v.length; ++i){
            if(v[i].vectorLength() > max.vectorLength()) max = v[i];
        }

        max.printVector();
    }
    
}
    //2.2
    double vectorLength(){
        return(Point.distancePoint(start, end));
    }

    //2.3
    boolean parallel(Vector b){
        return(start.slope(start, end) == b.start.slope(b.start, b.end));
    }

    //2.4
    Point vectorCoords(){
        double X = end.x - start.x;
        double Y = end.y - start.y;
        Point vectorCoords = new Point(X, Y);
        return(vectorCoords);
    }

    double product(Vector a, Vector b){
        return((a.vectorCoords().x * b.vectorCoords().x) + (a.vectorCoords().y * b.vectorCoords().y));
    }

    //2.5
    double angle(Vector a, Vector b){
        return(Math.acos(product(a, b) / (a.vectorLength() * b.vectorLength())));
    }

    //2.6
    Vector sum(Vector b){
        double x = vectorCoords().x + b.vectorCoords().x;
        double y = vectorCoords().y + b.vectorCoords().y;
        Point finalPoint = new Point(x, y);
        Point zero = new Point(0, 0); //hamozvac chem chista te che cz vector chenq ancel :(
        Vector sum = new Vector(zero, finalPoint);
        return(sum);
    }

    //2.7
    void maxLength(Vector[]v){
        Vector max = v[0];

        for(int i = 0; i < v.length; ++i){
            if(v[i].vectorLength() > max.vectorLength()) max = v[i];
        }

        max.printVector();
    }


    
}
