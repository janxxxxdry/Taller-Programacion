import java.util.Scanner;

public class Peliculas {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        System.out.println("======================================");
        System.out.println(" ORDENAMIENTO DE PELÍCULAS");
        System.out.println("======================================");

        System.out.print("Ingrese la cantidad de películas: ");
        n = sc.nextInt();
        sc.nextLine();

        String titulo[] = new String[n];
        String genero[] = new String[n];
        int anio[] = new int[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nPelícula " + (i + 1));

            System.out.print("Título: ");
            titulo[i] = sc.nextLine();

            System.out.print("Año de lanzamiento: ");
            anio[i] = sc.nextInt();
            sc.nextLine();

            System.out.print("Género: ");
            genero[i] = sc.nextLine();
        }

        // Método burbuja para ordenar por año
        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (anio[j] > anio[j + 1]) {

                    int auxAnio = anio[j];
                    anio[j] = anio[j + 1];
                    anio[j + 1] = auxAnio;

                    String auxTitulo = titulo[j];
                    titulo[j] = titulo[j + 1];
                    titulo[j + 1] = auxTitulo;

                    String auxGenero = genero[j];
                    genero[j] = genero[j + 1];
                    genero[j + 1] = auxGenero;
                }
            }
        }

        System.out.println("\n======================================");
        System.out.println("PELÍCULAS ORDENADAS POR AÑO");
        System.out.println("======================================");

        for (int i = 0; i < n; i++) {

            System.out.println((i + 1) + ". " + titulo[i] + " | " + anio[i] + " | " + genero[i]);

        }

        sc.close();
    }
}