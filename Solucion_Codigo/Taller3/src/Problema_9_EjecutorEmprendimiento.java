class Emprendimiento {
    public String nombreComercial;
    public String sectorEconomico;
    public String ubicacion;
    private String propietario;
    private double capitalInicial;
    private int anioIniAct;
    private String ruc;
    public Emprendimiento() {}
    public Emprendimiento(String nombreComercial, String sectorEconomico, String ubicacion,
                          String propietario, double capitalInicial, String fechaIniAct,
                          String ruc) {
        this.nombreComercial  = nombreComercial;
        this.sectorEconomico  = sectorEconomico;
        this.ubicacion        = ubicacion;
        this.propietario      = propietario;
        this.capitalInicial   = capitalInicial;
        this.anioIniAct       = Integer.parseInt(fechaIniAct.substring(0, 4));
        this.ruc              = ruc;
    }
    public void actualizarInfo(String nombreComercial, String ubicacion) {
        this.nombreComercial = nombreComercial;
        this.ubicacion       = ubicacion;
    }
    public int calcularAntiguedad() {
        return 2026 - this.anioIniAct;
    }
    public String clasificarEmprendimiento() {
        if (this.capitalInicial < 10000) {
            return "Micro negocio";
        } else if (this.capitalInicial < 100000) {
            return "Pequeño negocio";
        } else {
            return "Mediano negocio";
        }
    }
    @Override
    public String toString() {
        return "Emprendimiento{" + "nombreComercial=" + nombreComercial + ", sectorEconomico=" + sectorEconomico + ", ubicacion=" + ubicacion + ", propietario=" + propietario + ", capitalInicial=" + capitalInicial + ", anioIniAct=" + anioIniAct + ", ruc=" + ruc + ", antiguedad=" + calcularAntiguedad() + " anios" + ", clasificacion=" + clasificarEmprendimiento() + '}';
    }
}
public class Problema_9_EjecutorEmprendimiento {
    public static void main(String[] args) {
        Emprendimiento emp1 = new Emprendimiento(
            "Sabores Lojanos", "Gastronomia", "Loja - Av. Universitaria",
            "Maria Rojas", 8500.00, "2019-03-15", "1104567890001"
        );
        System.out.println("Emprendimiento 1: " + emp1);

        Emprendimiento emp2 = new Emprendimiento(
            "TechLoja", "Tecnologia", "Loja - Calle Bolivar",
            "Carlos Pena", 45000.00, "2021-07-01", "1102345678001"
        );
        System.out.println("Emprendimiento 2: " + emp2);

        //informacion del emprendimiento 1
        emp1.actualizarInfo("Sabores Lojanos Premium", "Loja - Av. Pio Jaramillo");
        System.out.println("Emprendimiento 1 actualizado: " + emp1);
    }
}