// CONCEPTO 2: VARIABLES Y TIPOS DE DATOS

import java.util.*;

public class VariablesYTipos {
    public static void main(String[] args) {

        // EN JAVA DEBES ESPECIFICAR QUE TIPO DE DATOS ES CADA VARIABLE

        // TIPOS PRIMITIVOS
        int edad = 25;                    // Números enteros
        double precio = 19.99;            // Números con decimales
        boolean activo = true;            // Verdadero o falso
        char letra = 'A';                 // Un solo carácter
        
        System.out.println("=== TIPOS PRIMITIVOS ===");
        System.out.println("Edad (int): " + edad);
        System.out.println("Precio (double): " + precio);
        System.out.println("Activo (boolean): " + activo);
        System.out.println("Letra (char): " + letra);
        
        // OBJETOS - La variable almacena una "dirección" hacia el objeto
        String nombre = "Juan";           // Texto
        
        System.out.println("\n=== OBJETOS ===");
        System.out.println("Nombre (String): " + nombre);
        
        // DIFERENCIA CLAVE: COMPARACIÓN
        
        // PRIMITIVOS: Usa == para comparar valores
        int numero1 = 5;
        int numero2 = 5;
        
        if (numero1 == numero2) {
            System.out.println("\nNúmeros son iguales (primitivos)");
        }
        
        // OBJETOS: Usa .equals() para comparar contenido
        String texto1 = "Hola";
        String texto2 = "Hola";
        
        if (texto1.equals(texto2)) {
            System.out.println("Textos son iguales (objetos)");
        }
        
        // OPERACIONES CON VARIABLES
        System.out.println("\n=== OPERACIONES ===");
        // Operaciones matemáticas
        int a = 10;
        int b = 3;
        
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));       // División entera
        System.out.println("a % b = " + (a % b));       // Resto
        
        // División con decimales
        double c = 10.0;
        double d = 3.0;
        System.out.println("c / d = " + (c / d));       // División decimal
        
        // Concatenación de strings
        String saludo = "Hola";
        String mundo = "mundo";
        String mensaje = saludo + " " + mundo;
        System.out.println("Mensaje: " + mensaje);
        
        // MODIFICAR VARIABLES
        System.out.println("\n=== MODIFICAR VARIABLES ===");
        
        int contador = 0;
        System.out.println("Contador inicial: " + contador);
        
        contador = contador + 1;          // Forma larga
        System.out.println("Después de +1: " + contador);
        
        contador++;                       // Forma corta
        System.out.println("Después de ++: " + contador);
        
        contador += 5;                    // Agregar 5
        System.out.println("Después de += 5: " + contador);
        
        // CONSTANTES
        System.out.println("\n=== CONSTANTES ===");
        
        final int MAX_ESTUDIANTES = 30;   // No se puede cambiar
        final String UNIVERSIDAD = "UCN";
        
        System.out.println("Máximo estudiantes: " + MAX_ESTUDIANTES);
        System.out.println("Universidad: " + UNIVERSIDAD);
        
        // MAX_ESTUDIANTES = 40;  // ERROR - no se puede cambiar
        
        // CONVERSIONES DE TIPOS
        System.out.println("\n=== CONVERSIONES ===");
        
        // String a int
        String numeroTexto = "123";
        int numeroConvertido = Integer.parseInt(numeroTexto);
        System.out.println("String a int: " + numeroConvertido);
        
        // int a String
        int numero = 456;
        String numeroATexto = String.valueOf(numero);
        System.out.println("int a String: " + numeroATexto);
        
        // double a int (se pierde la parte decimal)
        double decimal = 15.99;
        int entero = (int) decimal;       // Casting
        System.out.println("double a int: " + entero);
        
        // VERIFICAR TIPOS
        System.out.println("\n=== VERIFICACIONES ===");
        
        // Verificar si string está vacío
        String vacio = "";
        if (vacio.isEmpty()) {
            System.out.println("String está vacío");
        }
        
        // Verificar si es null
        String nulo = null;
        if (nulo == null) {
            System.out.println("String es null");
        }
        
        // CONCEPTOS IMPORTANTES PARA TU PRUEBA:
        System.out.println("\n=== PARA TU PRUEBA ===");
        System.out.println("- int para números enteros (capacidades, pesos)");
        System.out.println("- double para cálculos con decimales (ingresos)");
        System.out.println("- String para textos (nombres de centros, robots)");
        System.out.println("- boolean para validaciones (true/false)");
        System.out.println("- Integer.parseInt() para convertir strings a números");
    }
    
}
