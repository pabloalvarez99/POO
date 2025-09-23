// CONCEPTO 4: BUCLES (FOR/WHILE)

public class BuclesForWhile {
    public static void main(String[] args) {

        // LOS BUCLUES PERMITEN REPETIR CODIGO MULTIPLES VECES

        // FOR TRADICIONAL
        System.out.println("FOR TRADICIONAL");

        // for (inicializacion; condicion; incremento)
        for (int i = 1; i <= 5; i++) {
            System.out.println("Numero: " + i);
        }
        
        // Ejemplo: Contar hacia atras
        System.out.println("\nContando hacia atras:");
        for (int i = 5; i >= 1; i--) {
            System.out.println("Cuenta regresiva: " + i);
        }

        // Ejemplo: De 2 en 2
        System.out.println("\nDe 2 en 2:");
        for (int i = 0; i <= 10; i += 2) {
            System.out.println("Par: " + i);
        }

        // WHILE
        System.out.println("\nWhile");

        int contador = 1;
        while (contador <= 3) {
            System.out.println("While contador: " + contador);
            contador++;  // MUY IMPORTANTE: incrementar para evitar bucle infinito
        }

        // DO-WHILE (ejecuta al menos una vez)
        System.out.println("DO WHILE");

        int numero = 10;
        do {
            System.out.println("Do-while numero: " + numero);
            numero--;
        } while (numero > 7);

        // BREAK Y CONTINUE
        System.out.println("\nBREAK Y CONTINUE");

        // BREAK - sale completamente del bucle
        System.out.println("Usando BREAK:");
        for (int i = 1; i <= 10; i++) {
            if (i == 6) {
                break;  // Sale del bucle cuando i es 6
            }
            System.out.println("Break i: " + i);
        }

        // CONTINUE - salta a la siguiente iteracion
        System.out.println("\nUsando CONTINUE:");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;  // Salta cuando i es 3
            }
            System.out.println("Continue i: " + i);            
        }

        // BUCLES ANIDADOS 
        System.out.println("BUCLES ANIDADOS");

        // Tabla de multiplicar
        for (int fila = 1; fila <= 3; fila++) {
            for (int col = 1; col <= 3; col++) {
                System.out.println(fila * col + "\t");
            }
            System.out.println();
        }

        // PROCESAR ARRAYS CON FOR TRADICIONAL

        String lineaFlota = "Centro_1,500,1000,500,5000";
        String[] partes = lineaFlota.split(",");

        System.out.println(lineaFlota);


    }
}
