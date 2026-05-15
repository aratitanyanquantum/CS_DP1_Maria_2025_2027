
public class Main {
    public static void main(String[] args) {

        Figure []fig = new Figure[5];

        fig[0] = new Rectangle(6, 7);
        fig[1] = new Triangle(3, 4, 5);
        fig[2] = new Circle(6);
        fig[3] = new Rectangle(67, 67);
        fig[4] = new Circle(7);

        for (int i = 0; i < 5; ++i) {

            System.out.println("Area: " + fig[i].area());
            System.out.println("Perimiter: " + fig[i].perimeter());
            System.out.println("-----------------");


        }
    }
}