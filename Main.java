import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== ATRACO EN LEONIDA: PLAN DEL GOLPE =====");

        // Parte A: arreglos (integrante 1)
        int[] botines = {4500, 1200, 8000, 3000, 6500};
        String[] etapas = {"Reconocimiento", "Ingreso", "Caja fuerte", "Escape", "Lavado"};
        int total = 0, mayor = botines[0], posicionMayor = 0;
        for (int i = 0; i < botines.length; i++) {
            total += botines[i];
            if (botines[i] > mayor) {
                mayor = botines[i];
                posicionMayor = i;
            }
        }
        double promedio = (double) total / botines.length;
        System.out.println("Etapas del golpe: " + etapas.length);
        System.out.println("Total del botin: $" + total);
        System.out.println("Promedio por etapa: $" + promedio);
        System.out.println("Etapa mas rentable: " + etapas[posicionMayor] + " ($" + mayor + ")");
        System.out.print("Numero de etapa (0 a 4): ");
        int numero = sc.nextInt();
        if (numero >= 0 && numero < etapas.length) {
            System.out.println(etapas[numero] + " deja $" + botines[numero]);
        } else {
            System.out.println("Indice fuera de rango: " + numero);
        }

        // Parte B: matrices (integrante 1)
        String[] zonas = {"Ambrosia", "Grassrivers", "Port Gellhorn"};
        String[] turnos = {"Madrugada", "Manana", "Tarde", "Noche"};
        int[][] policias = {{2,5,3,1},{4,4,6,2},{2,2,3,3}};
        int menorTotal = Integer.MAX_VALUE, zonaMenor = 0;
        int valorMinimo = policias[0][0], filaMinima = 0, columnaMinima = 0;
        System.out.println("Matriz de " + zonas.length + " zonas x " + turnos.length + " turnos");
        for (int i = 0; i < policias.length; i++) {
            int totalZona = 0;
            for (int j = 0; j < policias[i].length; j++) {
                totalZona += policias[i][j];
                if (policias[i][j] < valorMinimo) {
                    valorMinimo = policias[i][j];
                    filaMinima = i;
                    columnaMinima = j;
                }
            }
            System.out.println(zonas[i] + ": " + totalZona + " policias");
            if (totalZona < menorTotal) {
                menorTotal = totalZona;
                zonaMenor = i;
            }
        }
        System.out.println("Zona menos vigilada: " + zonas[zonaMenor] + " (" + menorTotal + ")");
        System.out.println("Mejor ventana: " + zonas[filaMinima] + " en turno " + turnos[columnaMinima] + " (valor minimo: " + valorMinimo + ")");

        // Parte C: colecciones (integrante 3)
        ArrayList<String> mochila = new ArrayList<>();
        mochila.add("Mascara");
        mochila.add("Taladro");
        mochila.add("Radio");
        mochila.add("Explosivo");
        System.out.println("Items: " + mochila.size());
        System.out.println("Segundo item: " + mochila.get(1));
        mochila.remove(1);
        System.out.println("Tras remove(1): " + mochila.size() + " items, segundo: " + mochila.get(1));
        System.out.println("Mochila final:");
        for (String item : mochila) System.out.println(" - " + item);

        // Parte D: clases y relaciones (integrante 4)
        Conductor lucia = new Conductor("Lucia", 8, 3000, "Pegassi Zorrusso");
        Conductor jason = new Conductor("Jason", 6, 2500, "Karin Sultan");
        Integrante cuervo = new Conductor("Cuervo", 9, 4000, "Coil Brawler");
        lucia.presentarse();
        jason.presentarse();
        lucia.entrenar(1);
        jason.entrenar(5);
        System.out.println("Nivel de Lucia tras entrenar 1: " + lucia.getNivel());
        System.out.println("Nivel de Jason tras entrenar 5: " + jason.getNivel());
        cuervo.presentarse();
        lucia.ficha();
        jason.ficha();
        cuervo.ficha();
        Golpe banco = new Golpe("Banco de Leonida", 2);
        Golpe joyeria = new Golpe("Joyeria Vice", 4);
        System.out.println("Reclutar a Lucia en Banco de Leonida: " + banco.reclutar(lucia));
        System.out.println("Reclutar a Jason en Banco de Leonida: " + banco.reclutar(jason));
        System.out.println("Reclutar a Cuervo en Banco de Leonida: " + banco.reclutar(cuervo));
        banco.mostrarEquipo();
        System.out.println("Reclutar a Cuervo en Joyeria Vice: " + joyeria.reclutar(cuervo));
        System.out.println("Pago total Banco de Leonida: $" + banco.pagoTotal());
        System.out.println("Pago total Joyeria Vice: $" + joyeria.pagoTotal());
        banco.comparar(joyeria);
        sc.close();
    }
}
