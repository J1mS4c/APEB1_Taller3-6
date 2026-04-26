class ProfesorInstituto {
    public String nombre;
    public String apellido;
    private double sueldoBasico;
    private double sueldoTotal;
    protected String cedula;
    public ProfesorInstituto() {}
    public ProfesorInstituto(String nombre, String apellido, double sueldoBasico, String cedula) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.sueldoBasico = sueldoBasico;
        this.cedula = cedula;
    }
    public void calcularSueldoTot() {
        this.sueldoTotal = this.sueldoBasico + (this.sueldoBasico * 0.20);
    }
    @Override
    public String toString() {
        return "ProfesorInstituto{" + "nombre=" + nombre + ", apellido=" + apellido + ", sueldoBasico=" + sueldoBasico + ", sueldoTotal=" + sueldoTotal + ", cedula=" + cedula + '}';
    }
}
public class Problema_6_EjecutorProfesorInstituto {
    public static void main(String[] args) {
 
        ProfesorInstituto p1 = new ProfesorInstituto("Carlos", "Ramirez", 1200.00, "1104567890");
        p1.calcularSueldoTot();
        System.out.println("Profesor 1: " + p1);
 
        ProfesorInstituto p2 = new ProfesorInstituto("Ana", "Torres", 950.00, "0987654321");
        p2.calcularSueldoTot();
        System.out.println("Profesor 2: " + p2);
    }
}