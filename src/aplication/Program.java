package aplication;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double xA, xB ,xC, yA, yB, yC;
        Locale.setDefault(Locale.US);
        System.out.print("Coloque as medidas do trinagulo X\n");
        xA = sc.nextDouble();
        xB = sc.nextDouble();
        xC = sc.nextDouble();

        System.out.print("Coloque as medidas do trinagulo Y\n");
        yA = sc.nextDouble();
        yB = sc.nextDouble();
        yC = sc.nextDouble();

        double p =(xA+xB+xC)/2.0;
        double areaX = Math.sqrt(p * (p-xA) * (p-xB) * (p-xC));

        p =(yA + yB + yC)/2.0;
        double areaY = Math.sqrt(p * (p-yA) * (p-yB) * (p-yC));

        System.out.printf("Triangulo X tem a area de %.2f%n",areaX);
        System.out.printf("Triangulo Y tem a area de %.2f%n",areaY);

        if(areaX > areaY){
            System.out.println("Maior area foi o X");
        }else {
            System.out.println("Maior area foi o Y");
        }

        sc.close();

    }
}
