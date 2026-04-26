class EquivalenteHoras{
    public int horas;
    public int minutos;
    public int segundos;
    public int dias;
    public EquivalenteHoras() {}
    public EquivalenteHoras(int horas) {
        this.horas = horas;
    }
    public void calcularEquivalentes(){
        this.minutos = this.horas * 60;
        this.segundos = this.horas * 3600;
        this.dias = this.horas / 24;
    }

    @Override
    public String toString() {
        return "EquivalenteHoras{" + "horas=" + horas + ", minutos=" + minutos + ", segundos=" + segundos + ", dias=" + dias + '}';
    }
    
}
public class Problema_2_EjecutorEquivalenteHoras {
    public static void main(String[] args) {
        EquivalenteHoras eh1 = new EquivalenteHoras(2);
        eh1.calcularEquivalentes();
        System.out.println("Eh1: "+ eh1);
    }
}
