// CONCEPTO 3: CONDICIONES IF/ELSE

public class CondicionesIfElse {
    public static void main(String[] args) {

        // LAS CONDICIONES PERMITEN QUE TU PROGRAMA TOME DECISIONES

        // IF BASICO
        System.out.println("IF BASICO")

        int edad = 18;

        if (edad >= 18) {
            System.out.println("Es mayor de edad");
        }
        // IF-ELSE
        System.out.println("\n=== IF-ELSE ===");
        
        int temperatura = 25;
        
        if (temperatura > 30) {
            System.out.println("Hace calor");
        } else {
            System.out.println("Temperatura agradable");
        }
        
        // MÚLTIPLES CONDICIONES (IF-ELSE IF-ELSE)
        System.out.println("\n=== MÚLTIPLES CONDICIONES ===");
        
        int nota = 85;
        
        if (nota >= 90) {
            System.out.println("Excelente");
        } else if (nota >= 80) {
            System.out.println("Muy bueno");
        } else if (nota >= 70) {
            System.out.println("Bueno");
        } else if (nota >= 60) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }
        
        // OPERADORES DE COMPARACIÓN
        System.out.println("\n=== OPERADORES DE COMPARACIÓN ===");
        
        int a = 10;
        int b = 20;
        
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a == b: " + (a == b));    // Igual
        System.out.println("a != b: " + (a != b));    // Diferente
        System.out.println("a > b: " + (a > b));      // Mayor que
        System.out.println("a < b: " + (a < b));      // Menor que
        System.out.println("a >= b: " + (a >= b));    // Mayor o igual
        System.out.println("a <= b: " + (a <= b));    // Menor o igual
        
        // OPERADORES LÓGICOS
        System.out.println("\n=== OPERADORES LÓGICOS ===");
        
        boolean esEstudiante = true;
        int ingresos = 15000;
        
        // AND (&&) - AMBAS condiciones deben ser verdaderas
        if (esEstudiante && ingresos < 20000) {
            System.out.println("Califica para descuento estudiantil");
        }
        
        // OR (||) - AL MENOS UNA condición debe ser verdadera
        if (edad < 18 || edad > 65) {
            System.out.println("Descuento por edad");
        } else {
            System.out.println("Precio normal");
        }
        
        // NOT (!) - Invierte el valor lógico
        boolean tieneDescuento = false;
        if (!tieneDescuento) {
            System.out.println("No tiene descuento");
        }
        
        // COMPARAR STRINGS
        System.out.println("\n=== COMPARAR STRINGS ===");
        
        String nombre1 = "Juan";
        String nombre2 = "Juan";
        String nombre3 = "Pedro";
        
        // CORRECTO: Usar .equals() para strings
        if (nombre1.equals(nombre2)) {
            System.out.println("Los nombres son iguales");
        }
        
        if (!nombre1.equals(nombre3)) {
            System.out.println("Los nombres son diferentes");
        }
        
        // VERIFICAR NULL antes de usar .equals()
        String nombre4 = null;
        
        // FORMA SEGURA de comparar con null
        if (nombre4 == null) {
            System.out.println("nombre4 es null");
        }
        
        // APLICACIÓN EN TU PRUEBA
        System.out.println("\n=== EJEMPLOS PARA TU PRUEBA ===");
        
        // PROBLEMA A: Validar solicitud de envío
        int pesoCarga = 11000;
        int capacidadRequerida = 10000;
        
        System.out.println("Validando solicitud: peso=" + pesoCarga + ", capacidad=" + capacidadRequerida);
        
        if (pesoCarga > capacidadRequerida) {
            System.out.println("❌ Solicitud rechazada: peso excede capacidad");
        } else {
            System.out.println("✅ Solicitud válida en peso");
        }
        
        // PROBLEMA A: Verificar disponibilidad de camión
        boolean centroExiste = true;
        boolean camionDisponible = false;
        
        if (!centroExiste) {
            System.out.println("❌ Centro no existe");
        } else if (!camionDisponible) {
            System.out.println("❌ No hay camión disponible");
        } else {
            System.out.println("✅ Camión asignado");
        }
        
        // PROBLEMA B: Verificar construcción de robot
        int piezasDisponibles = 5;
        int piezasNecesarias = 4;
        int robotsConstructs = 8;
        int limiteMaximo = 10;
        
        System.out.println("\nValidando construcción de robot:");
        
        boolean puedesConstruir = true;
        String razon = "";
        
        if (piezasDisponibles < piezasNecesarias) {
            puedesConstruir = false;
            razon = "No hay suficientes piezas";
        } else if (robotsConstructs >= limiteMaximo) {
            puedesConstruir = false;
            razon = "Límite máximo alcanzado";
        }
        
        if (puedesConstruir) {
            System.out.println("✅ Robot puede ser construido");
        } else {
            System.out.println("❌ No se puede construir: " + razon);
        }
        
        // CONDICIONES COMPLEJAS
        System.out.println("\n=== CONDICIONES COMPLEJAS ===");
        
        String centro = "Centro_4";
        int capacidad = 5000;
        boolean centroTieneCamion = true;
        
        // Combinar múltiples condiciones
        if (centro.equals("Centro_4") && capacidad >= 5000 && centroTieneCamion) {
            System.out.println("Todas las condiciones se cumplen");
        }
        
        // TERNARIO (OPERADOR CONDICIONAL)
        System.out.println("\n=== OPERADOR TERNARIO ===");
        
        int puntos = 85;
        String resultado = (puntos >= 70) ? "Aprobado" : "Reprobado";
        System.out.println("Resultado: " + resultado);
        
        // CONCEPTOS CLAVE PARA TU PRUEBA
        System.out.println("\n=== CONCEPTOS CLAVE ===");
        System.out.println("- if/else para validaciones");
        System.out.println("- && (AND) para múltiples condiciones");
        System.out.println("- || (OR) para alternativas");
        System.out.println("- .equals() para comparar strings");
        System.out.println("- Verificar null antes de usar objetos");
        System.out.println("- Combinar condiciones para lógica compleja");

    }
}
