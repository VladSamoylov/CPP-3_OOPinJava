import java.util.Scanner;

public class Main {
    static final String COLOR_ANSI_RED = "\033[31m";
    static final String COLOR_ANSI_GREEN = "\033[32m";
    static final String COLOR_ANSI_BLUE = "\033[34m";
    static final String COLOR_ANSI_YELLOW = "\033[33m";
    static final String COLOR_ANSI_FIOL = "\033[35m";
    static final String COLOR_ANSI_RESET = "\033[0m";

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int task = 0;
        do {
            System.out.println("\n!-Welcome to the labor 3");
            System.out.printf("%-40s %s\n", "Find area&volume of Shape", COLOR_ANSI_YELLOW + "-- 1" + COLOR_ANSI_RESET);
            System.out.printf("%-40s %s\n", "Find edges&perimeter of Triangle", COLOR_ANSI_YELLOW + "-- 2" + COLOR_ANSI_RESET);
            System.out.printf("%-40s %s\n", "Exit", COLOR_ANSI_YELLOW + "-- 0" + COLOR_ANSI_RESET);
            System.out.print("!-Enter the task: ");
            task = scan.nextInt();

            switch (task){
                case 1:
                    Shape[] shape = new Shape[2];
                    shape[0] = new Cylinder(3, 5);
                    shape[1] = new Tetrahedron(5);

                    for (Shape s : shape) {
                        System.out.printf(COLOR_ANSI_YELLOW + s.GetShapeName() + COLOR_ANSI_RESET + "\n Surface area: " + COLOR_ANSI_FIOL + "%.1f" + COLOR_ANSI_RESET + "\n", s.Area());
                        System.out.printf(" Volume: " + COLOR_ANSI_FIOL + "%.1f" + COLOR_ANSI_RESET + "\n", s.Volume());
                    }
                    break;
                case 2:
                    Triangle t = new Triangle(new int[]{2, 2}, new int[]{3, 1}, new int[]{1, 1});
                    double[] ABC = t.GetEdges();
                    System.out.println("!-Edges of triangle :");
                    System.out.printf("AB -  " + COLOR_ANSI_GREEN + "%.1f" + COLOR_ANSI_RESET + '\n', ABC[0]);
                    System.out.printf("BC -  " + COLOR_ANSI_GREEN + "%.1f" + COLOR_ANSI_RESET + '\n', ABC[1]);
                    System.out.printf("CA -  " + COLOR_ANSI_GREEN + "%.1f" + COLOR_ANSI_RESET + '\n', ABC[2]);
                    System.out.printf("Perimeter: " + COLOR_ANSI_RED + "%.1f" + COLOR_ANSI_RESET + "\n" ,t.Perimeter());
                    break;
            }
        } while(task != 0);
    }
}

abstract class Shape {
    abstract double Volume();
    abstract double Area();
    abstract String GetShapeName();
}

class Cylinder extends Shape {
    double radius;
    double height;

    Cylinder(double radius, double height){
        this.radius = radius;
        this.height = height;
    }

    @Override
    double Volume() {
        return Math.PI * Math.pow(this.radius, 2) * this.height;
    }

    @Override
    double Area() {
        return 2 * Math.PI * this.radius * (this.radius + this.height);
    }

    @Override
    String GetShapeName() {
        return "Cylinder";
    }
}

class Tetrahedron extends Shape {
    double edge;

    Tetrahedron(double edge) {
        this.edge = edge;
    }

    @Override
    double Volume() {
        return Math.pow(this.edge, 3) / (6 * Math.sqrt(2));
    }

    @Override
    double Area() {
        return Math.sqrt(3) * Math.pow(this.edge, 2);
    }

    @Override
    String GetShapeName() {
        return "Tetrahedron";
    }
}

class Triangle {
    int[] A;
    int[] B;
    int[] C;

    Triangle(int[] A, int[] B, int[] C) {
        this.A = A;
        this.B = B;
        this.C = C;
    }

    private double GetEdge(int[] fPoint, int[] sPoint) {
        return Math.sqrt(Math.pow(sPoint[0] - fPoint[0], 2) + Math.pow(sPoint[1] - fPoint[1], 2));
    }

    double[] GetEdges(){
        return new double[]{this.GetEdge(this.A, this.B), this.GetEdge(this.B, this.C), this.GetEdge(this.C, this.A)};
    }

    double Perimeter() {
        return this.GetEdge(this.A, this.B) + this.GetEdge(this.B, this.C) + this.GetEdge(this.C, this.A);
    }
}