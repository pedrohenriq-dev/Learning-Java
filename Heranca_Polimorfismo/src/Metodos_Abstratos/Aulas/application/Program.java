package Metodos_Abstratos.Aulas.application;

import Metodos_Abstratos.Aulas.entities.Circle;
import Metodos_Abstratos.Aulas.entities.Rectangle;
import Metodos_Abstratos.Aulas.entities.Shape;
import Metodos_Abstratos.Aulas.entities_enum.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of shapes: ");
        int n = sc.nextInt();

        List<Shape> shapeList = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            System.out.println("Shape #" + (i + 1) + " data:");

            System.out.print("Rectangle or Circle (r/c)? ");
            char verification = sc.next().charAt(0);

            System.out.print("Color (BLACK/BLUE/RED): ");
            Color color = Color.valueOf(sc.next());

            if(verification == 'r' || verification == 'R') {
                System.out.print("Width: ");
                double width = sc.nextDouble();

                System.out.print("Height: ");
                double height = sc.nextDouble();

                shapeList.add(new Rectangle(color, width, height));
            }
            else if(verification == 'c' || verification == 'C') {
                System.out.print("Radius: ");
                double radius = sc.nextDouble();

                shapeList.add(new Circle(color, radius));
            }
        }

        System.out.println();

        System.out.println("SHAPE AREAS:");

        for(Shape list : shapeList) {
            System.out.printf("%.2f%n", list.area());
        }

        sc.close();
    }
}
