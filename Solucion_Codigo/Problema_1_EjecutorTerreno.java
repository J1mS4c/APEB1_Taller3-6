class Terreno{
    public int anchoTerreno;
    public int largoTerreno;
    public double valorMc;
    public double costoTerreno;

    public Terreno() { }

    public Terreno(int anchoTerreno, int largoTerreno, double valorMc) {
        this.anchoTerreno = anchoTerreno;
        this.largoTerreno = largoTerreno;
        this.valorMc = valorMc;
    }
    public void calcularCostoTerreno(){
        int areaTerreno;
        areaTerreno = this.anchoTerreno * this.largoTerreno;
        this.costoTerreno = (areaTerreno * this.valorMc);
    }

    @Override
    public String toString() {
        return "Terreno{" + "anchoTerreno=" + anchoTerreno + ", largoTerreno=" + largoTerreno + ", valorMc=" + valorMc + ", costoTerreno=" + costoTerreno + '}';
    }    
}
public class Problema_1_EjecutorTerreno {
    public static void main(String[] args) {
        Terreno terr1 = new Terreno(3, 2, 3);
        terr1.calcularCostoTerreno();
        System.out.println("Terreno 1: "+terr1);
    }
}
