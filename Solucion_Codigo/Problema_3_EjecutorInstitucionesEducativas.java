class InstitucionesEducativas{
    public String nombre;
    public String tipoIns;
    public int numeroAlum;
    public int numeroDocentes;
    public int numeroSedes;
    public double gastoPorEst;
    public double presupuesto;
    public InstitucionesEducativas() {}

    public InstitucionesEducativas(String nombre, String tipoIns, int numeroAlum, int numeroDocentes, int numeroSedes, double gastoPorEst) {
        this.nombre = nombre;
        this.tipoIns = tipoIns;
        this.numeroAlum = numeroAlum;
        this.numeroDocentes = numeroDocentes;
        this.numeroSedes = numeroSedes;
        this.gastoPorEst = gastoPorEst;
    }

    public void calcularPresupuesto(){
        this.presupuesto = this.numeroAlum * this.gastoPorEst;
        
    }

    @Override
    public String toString() {
        return "InstitucionesEducativas{" + "nombre=" + nombre + ", tipoIns=" + tipoIns + ", numeroAlum=" + numeroAlum + ", numeroDocentes=" + numeroDocentes + ", numeroSedes=" + numeroSedes + ", gastoPorEst=" + gastoPorEst + ", presupuesto=" + presupuesto + '}';
    }
    
}
public class Problema_3_EjecutorInstitucionesEducativas {
    public static void main(String[] args) {
        InstitucionesEducativas ie1 = new InstitucionesEducativas("Matista ", "Privada", 100, 50, 5, 12.50);
        ie1.calcularPresupuesto();
        System.out.println("Instutucion Educativa 1 = "+ ie1);
                
    }
}
