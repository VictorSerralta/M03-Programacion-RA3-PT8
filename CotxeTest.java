package Problema1;
import java.util.Scanner;

public class CotxeTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Quin es el model del Cotxe1: ");
        String modelCotxe1 = sc.nextLine();
        System.out.println("Quina es la matricula del Cotxe1: ");
        String matricula1 = sc.nextLine();

        System.out.println("Quin es el model del Cotxe2: ");
        String modelCotxe2 = sc.nextLine();
        System.out.println("Quina es la matricula del Cotxe2: ");
        String matricula2 = sc.nextLine();

        sc.close();

        Cotxe cotxe1 = new Cotxe();
        Cotxe cotxe2 = new Cotxe();

        cotxe1.setModel(modelCotxe1);
        cotxe1.setMatricula(matricula1);
        cotxe2.setModel(modelCotxe2);
        cotxe2.setMatricula(matricula2);

        System.out.println("El model del Cotxe1 es: "+ cotxe1.getModel()+" i la matricula es: "+ cotxe1.getMatriucla());
        System.out.println("El model del Cotxe2 es: "+ cotxe2.getModel()+" i la matricula es: "+ cotxe2.getMatriucla());

    }
}