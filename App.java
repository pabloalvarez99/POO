public class App {
    public static void main(String[] args) {
        Persona p1 = new Persona("11111111", "Ximena");
        Persona p2 = new Persona("22222222", "Maria");
        Persona p3 = new Persona("33333333", "Fernando");

        p2.setDireccion("Punta Arenas");
        p3.setDireccion("Santiago");

        Persona.configurarSueldoMínimo(1000);

        System.out.println("Sueldo de p2 es " + p2.obtenerSueldo());
        System.out.println("Sueldo de p3 es " + p3.obtenerSueldo());
    }
}
