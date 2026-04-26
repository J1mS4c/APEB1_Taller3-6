class Estudiante {
    public String nombre;
    public double calificacion1;
    public double calificacion2;
    public double calificacion3;
    public double promedio;
    public Estudiante() {}
    public Estudiante(String nombre, double calificacion1, double calificacion2, double calificacion3) {
        this.nombre = nombre;
        this.calificacion1 = calificacion1;
        this.calificacion2 = calificacion2;
        this.calificacion3 = calificacion3;
    }
    public double calcularPromedio() {
        this.promedio = (this.calificacion1 + this.calificacion2 + this.calificacion3) / 3;
        return this.promedio;
    }
    public String aprobadoReprobado() {
        if (this.promedio >= 6.5) {
            return "Aprobado";
        } else {
            return "Reprobado";
        }
    }
    @Override
    public String toString() {
        return "Estudiante{" + "nombre=" + nombre + ", calificacion1=" + calificacion1 + ", calificacion2=" + calificacion2 + ", calificacion3=" + calificacion3 + ", promedio=" + promedio + ", estado=" + aprobadoReprobado() + '}';
    }
}
public class Problema_5_EjecutorEstudiante {
    public static void main(String[] args) {
        //aleatorias entre 0.0 y 10.0
        double cal1 = Math.round((Math.random() * 10) * 10.0) / 10.0;
        double cal2 = Math.round((Math.random() * 10) * 10.0) / 10.0;
        double cal3 = Math.round((Math.random() * 10) * 10.0) / 10.0;
        Estudiante e1 = new Estudiante("Maria Garcia", cal1, cal2, cal3);
        e1.calcularPromedio();
        System.out.println("Estudiante 1: " + e1);
        double cal4 = Math.round((Math.random() * 10) * 10.0) / 10.0;
        double cal5 = Math.round((Math.random() * 10) * 10.0) / 10.0;
        double cal6 = Math.round((Math.random() * 10) * 10.0) / 10.0;
        Estudiante e2 = new Estudiante("Juan Perez", cal4, cal5, cal6);
        e2.calcularPromedio();
        System.out.println("Estudiante 2: " + e2);
 
    }
}
 