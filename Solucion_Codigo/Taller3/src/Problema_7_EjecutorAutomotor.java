class Automotor {
    protected String cedulaDuenio;
    public String marcaVehiculo;
    public int anioFabricacion;
    public double valorVehiculo;
    public double valorMatricula;
 
    public Automotor() {}
 
    public Automotor(String cedulaDuenio, String marcaVehiculo, int anioFabricacion, double valorVehiculo) {
        this.cedulaDuenio = cedulaDuenio;
        this.marcaVehiculo = marcaVehiculo;
        this.anioFabricacion = anioFabricacion;
        this.valorVehiculo = valorVehiculo;
    }
 
    public double calcularValorMatri() {
        int aniosAntiguedad = 2026 - this.anioFabricacion;
        this.valorMatricula = (this.valorVehiculo * 0.00002) * aniosAntiguedad;
        return this.valorMatricula;
    }
 
    @Override
    public String toString() {
        return "Automotor{" + "cedulaDuenio=" + cedulaDuenio + ", marcaVehiculo=" + marcaVehiculo + ", anioFabricacion=" + anioFabricacion + ", valorVehiculo=" + valorVehiculo + ", valorMatricula=" + valorMatricula + '}';
    }
}
 
public class Problema_7_EjecutorAutomotor {
    public static void main(String[] args) {
 
        Automotor a1 = new Automotor("1104567890", "Toyota", 2018, 15000.00);
        a1.calcularValorMatri();
        System.out.println("Automotor 1: " + a1);
 
        Automotor a2 = new Automotor("0987654321", "Chevrolet", 2015, 9500.00);
        a2.calcularValorMatri();
        System.out.println("Automotor 2: " + a2);
 
    }
}