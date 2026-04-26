class Terreno{
    public int anchoTerreno;
    public int largoTerreno;
    public double valorMC;
    public double costoTerreno;
    public Terreno() {}
    public Terreno(int anchoTerreno, int largoTerreno, double valorMC) {
        this.anchoTerreno = anchoTerreno;
        this.largoTerreno = largoTerreno;
        this.valorMC = valorMC;
    }
    public void calcularCostoTerreno(){
        int areaTerreno;
        areaTerreno = this.anchoTerreno*this.largoTerreno;
        this.costoTerreno = (areaTerreno * this.valorMC);
    }

    @Override
    public String toString() {
        return "Terreno{" + "anchoTerreno=" + anchoTerreno + ", largoTerreno=" + largoTerreno + ", valorMC=" + valorMC + ", costoTerreno=" + costoTerreno + '}';
    }
    
    
}
public class Problema_1_EjecutorTerreno {
    public static void main(String[] args) {
        Terreno terr1 = new Terreno(3, 2, 1);
        System.out.println("Terreno1: " + terr1);
    }
}
