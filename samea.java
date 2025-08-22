package avaliação;

import java.util.Scanner;

public class samea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" Qual sua primeira nota?");
        Double primeiranota = input.nextDouble();
        System.out.println(" qual sua segunda nota?");
        Double segundanota = input.nextDouble();
        System.out.println(" qual sua terceira nota?");
        Double teceiranota = input.nextDouble();
        System.out.println(" qual sua quarta nota?");
        Double quartanota = input.nextDouble();
        System.out.println(" qual sua quinta nota?");
        Double quintanota = input.nextDouble();
        System.out.println(" qual sua sexta nota?");
        Double sextanota = input.nextDouble();
        System.out.println(" qual sua setima nota?");
        Double setimanota = input.nextDouble();
        System.out.println(" qual sua oitava nota?");
        Double oitavanota = input.nextDouble();


        double Media1B = (primeiranota + segundanota) / 2;
        System.out.println("A minha media do 1B: " + Media1B);

        double Media2B = (teceiranota + quartanota) / 2;
        System.out.println("A minha media do 2B: " + Media2B);

        double Media3B = (quintanota + sextanota) / 2;
        System.out.println("A minha media do 3B: " + Media3B);

        double Media4B = (setimanota + oitavanota) / 2;
        System.out.println("A minha media do 4B: " + Media4B);

        double simestre1 = (Media1B + Media2B) / 2;
        System.out.println("A minha nota do simestre1: " + simestre1);

        double simestre2 = (Media3B + Media4B) / 2;
        System.out.println("A minha nota do simestre2: " + simestre2);

        double MediaTotal = (simestre1 + simestre2) / 2;
        System.out.println("A minha Mediatotal é: " + MediaTotal);
    }
}