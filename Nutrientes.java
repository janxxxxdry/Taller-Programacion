import java.util.Scanner;

public class Nutrientes {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int cantidad;
        String nombre;
        String grupo;
        double gramos;

        double calorias = 0;
        double proteinas = 0;
        double grasas = 0;
        double carbohidratos = 0;

        System.out.println("======================================");
        System.out.println(" SISTEMA DE CONTROL NUTRICIONAL");
        System.out.println("======================================");

        System.out.print("¿Cuántos ingredientes desea ingresar?: ");
        cantidad = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= cantidad; i++) {

            System.out.println("\nIngrediente " + i);

            System.out.print("Nombre: ");
            nombre = sc.nextLine();

            System.out.print("Cantidad en gramos: ");
            gramos = sc.nextDouble();
            sc.nextLine();

            System.out.print("Grupo (caloria, proteina, grasa, carbohidrato): ");
            grupo = sc.nextLine().toLowerCase();

            switch (grupo) {

                case "caloria":
                    calorias += gramos;
                    break;

                case "proteina":
                    proteinas += gramos;
                    break;

                case "grasa":
                    grasas += gramos;
                    break;

                case "carbohidrato":
                    carbohidratos += gramos;
                    break;

                default:
                    System.out.println("Grupo no válido.");
            }
        }

        double total = calorias + proteinas + grasas + carbohidratos;

        System.out.println("\n========== RESULTADOS ==========");
        System.out.println("Calorías: " + calorias + " g");
        System.out.println("Proteínas: " + proteinas + " g");
        System.out.println("Grasas: " + grasas + " g");
        System.out.println("Carbohidratos: " + carbohidratos + " g");
        System.out.println("Total: " + total + " g");

        if (total <= 600) {
            System.out.println("\nValor nutricional: ACEPTABLE");
        } else {
            System.out.println("\nValor nutricional: NO ACEPTABLE");
        }

        sc.close();
    }
}