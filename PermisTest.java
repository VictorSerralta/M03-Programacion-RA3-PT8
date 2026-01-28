package Problema2;

import java.util.Scanner;

public class PermisTest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Quin es el teu nom?  ");
        String nom = sc.nextLine();
        System.out.println("Quin es el teu tipus de permis de conduir? ");
        String tipusPermis = sc.nextLine();
        System.out.println("Quants punts et queden en el teu carnet? ");
        int punts = sc.nextInt();
        System.out.println("Quants punts t'han tret?");
        int treurePunts = sc.nextInt();

        sc.close();

        PermisConduir permisConduir = new PermisConduir();

        permisConduir.setNom(nom);
        permisConduir.setTipusPermis(tipusPermis);
        permisConduir.setPunts(punts);

        permisConduir.imprimirPermis();
        permisConduir.restarPunts(treurePunts);

        System.out.println("\nEl teu nom es: "+ permisConduir.getNom()+" el teu tipus de permis de conduir es: "+ permisConduir.getTipusPermis()+" y et queden "+permisConduir.getPunts()+ " punts.");

    }
}
