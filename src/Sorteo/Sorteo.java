package Sorteo;
import java.util.List;
import java.util.Random;

public class Sorteo {
	
	public static void realizarSorteo(List<String> lista, Random rand, int contador) {
        
		//Se emperajan los equipos de manera aleatoria eliminandolos del arraylist
        if (lista.size() < 2) {
            return;
        }

        String equipo1 = lista.remove(rand.nextInt(lista.size()));
        String equipo2 = lista.remove(rand.nextInt(lista.size()));

        System.out.println("Partido " + contador + ": " + equipo1 + " vs " + equipo2);
        
        realizarSorteo(lista, rand, contador + 1);
    }
	
}
