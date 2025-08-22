

package avaliação;

import java.util.Scanner;

public class samea2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Temperatura digitada: " + " °C");
        double celsius = input.nextDouble();

        double fahrenheit =(celsius * 9 / 5) + 32;
        System.out.println("Temperatura Fahrenheit : " + fahrenheit);

        double kelvin =(celsius + 237.15);
        System.out.println("Temperatura kelvin : " + kelvin);
    }
}

