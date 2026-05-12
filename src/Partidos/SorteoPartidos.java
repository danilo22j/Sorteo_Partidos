package Partidos;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import Sorteo.*;

public class SorteoPartidos {
	public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Random random = new Random();
        String opcion;

        //Realizamos un menu con el Do-While y el Switch-Case
        do {
            System.out.println("Programa de Sorteo de Equipos DJ");
            System.out.println("Etapas del Torneo disponibles: ");
            System.out.println("octavos");
            System.out.println("cuartos");
            System.out.println("semifinales");
            System.out.println("finales");
            
            System.out.print("\nSeleccione la etapa: ");
            String etapa = teclado.nextLine().toLowerCase();

            int numEquipos = 0;

            switch (etapa) {
                case "octavos":
                    numEquipos = 16;
                    break;
                case "cuartos":
                    numEquipos = 8;
                    break;
                case "semifinales":
                    numEquipos = 4;
                    break;
                case "finales":
                    numEquipos = 2;
                    break;
                default:
                    System.out.println("Selecion Incorrecta.");
            }

            //Se procede a realizar el Arraylist para la lista del los equipos 
            if (numEquipos > 0) {
                List<String> equipos = new ArrayList<>();
                System.out.println("Ingrese los " + numEquipos + " equipos:");
                
                for (int i = 1; i <= numEquipos; i++) {
                    System.out.print("Equipo " + i + ": ");
                    equipos.add(teclado.nextLine());
                }
                
                //Se hace el llamamado al metodo del sorteo
                System.out.println("\nSorteo de los Partidos");
                Sorteo.realizarSorteo(equipos, random, 1);
            }

            System.out.println("¿Desea continuar ?(si) ");
            System.out.println("Salir del Sorteo ingrese cualquier letra excepto si");
            opcion = teclado.nextLine();

        } while (opcion.equalsIgnoreCase("si"));
        System.out.println("Saliendo del Sorteo de los Partidos");
        teclado.close();
    }
}
