public class Persona {
    private String rut;
    private String nombre;
    private String dirección;
    private static int sueldoMínimo;

    public Persona(String elRut, String elNombre) {
        rut = elRut;
        nombre = elNombre;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRut() {
        return rut;
    }

    public String getDirección() {
        return dirección;
    }

    public String getDirecciónEnMayúsculas() {

        return dirección.toUpperCase();
    }

    public static void configurarSueldoMínimo(int valor) {
        sueldoMínimo = valor;
    }
    public void setDirección(String dir) { 
        this.dirección = dir; 
    }
    public int obtenerSueldo() {
        double f = 1.8;
        if (this.direccion.equals("Santiago")) {
            f = 1.2;
        } return (int) (sueldoMinimo * f);
    }
    
    
}
