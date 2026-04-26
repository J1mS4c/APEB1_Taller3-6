class CandidatoPresidencial {
    public String nombre;
    public int edad;
    public String partPolitico;
    public String planGob;
    public int numPropuestas;
    public CandidatoPresidencial() {}
    public CandidatoPresidencial(String nombre, String partPolitico) {
        this.nombre       = nombre;
        this.partPolitico = partPolitico;
    }
    public CandidatoPresidencial(String nombre, int edad, String partPolitico, String planGob, int numPropuestas) {
        this.nombre        = nombre;
        this.edad          = edad;
        this.partPolitico  = partPolitico;
        this.planGob       = planGob;
        this.numPropuestas = numPropuestas;
    }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getPartPol() { return partPolitico; }
    public void setPartPol(String partPolitico) { this.partPolitico = partPolitico; }

    public String getPlanGob() { return planGob; }
    public void setPlanGob(String planGob) { this.planGob = planGob; }

    public int getNumProp() { return numPropuestas; }

    public boolean cumpleRequiEdad() {
        return this.edad >= 35;
    }
    @Override
    public String toString() {
        return "CandidatoPresidencial{" + "nombre=" + nombre + ", edad=" + edad + ", partPolitico=" + partPolitico + ", planGob=" + planGob + ", numPropuestas=" + numPropuestas + ", cumpleEdad=" + cumpleRequiEdad() + '}';
    }
}
public class Problema_10_EjecutorCandidatoPresidencial {
    public static void main(String[] args) {

        //solo nombre y partido
        CandidatoPresidencial c1 = new CandidatoPresidencial("Pedro Sanchez", "Movimiento Ciudadano");
        System.out.println("Candidato 1 (basico): " + c1);

        //Completar datos
        c1.setEdad(42);
        c1.setPlanGob("Educacion y salud gratuita");
        System.out.println("Candidato 1 (actualizado): " + c1);

        //Constructor completo
        CandidatoPresidencial c2 = new CandidatoPresidencial(
            "Ana Torres", 38, "Partido Renovacion",
            "Seguridad y empleo para todos", 12
        );
        System.out.println("Candidato 2 (completo): " + c2);

        //no cumple requisito de edad
        CandidatoPresidencial c3 = new CandidatoPresidencial(
            "Diego Mora", 30, "Alianza Progresista",
            "Tecnologia e innovacion", 8
        );
        System.out.println("Candidato 3 (menor edad): " + c3);
        System.out.println("Cumple requisito de edad: " + c3.cumpleRequiEdad());

    }
}