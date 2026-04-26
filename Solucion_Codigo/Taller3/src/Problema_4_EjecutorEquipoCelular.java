class EquipoCelular {
    public String sistemaOp;
    public double tamPantalla;
    public double costoInicial;
    private double costoFinal;
    private double porcentajeIva;
    private double ivaFinal;
    protected String dirMac;
    protected String infoImei;
    public EquipoCelular() {}
    public EquipoCelular(String sistemaOp, double tamPantalla,
                        double costoInicial, double porcentajeIva,
                        String dirMac, String infoImei) {
        this.sistemaOp     = sistemaOp;
        this.tamPantalla   = tamPantalla;
        this.costoInicial  = costoInicial;
        this.porcentajeIva = porcentajeIva;
        this.dirMac        = dirMac;
        this.infoImei      = infoImei;
    }
    public double calcularIva() {
        this.ivaFinal = this.costoInicial * (this.porcentajeIva / 100);
        return this.ivaFinal;
    }
    public void calcularCostoFinal() {
        this.costoFinal = this.costoInicial + this.calcularIva();
    }
    @Override
    public String toString() {
        return "EquipoCelular{" + "sistemaOp=" + sistemaOp + ", tamPantalla=" + tamPantalla + ", costoInicial=" + costoInicial + ", porcentajeIva=" + porcentajeIva + ", ivaFinal=" + ivaFinal + ", costoFinal=" + costoFinal + ", dirMac=" + dirMac + ", infoImei=" + infoImei + '}';
    }
}
public class Problema_4_EjecutorEquipoCelular {
    public static void main(String[] args) {
        EquipoCelular ec1 = new EquipoCelular(
            "Android", 6.5, 850.00, 15,
            "AA:BB:CC:DD:EE:FF", "352099001761481"
        );
        ec1.calcularCostoFinal();
        System.out.println("Equipo Celular 1: " + ec1);
 
        EquipoCelular ec2 = new EquipoCelular(
            "iOS", 6.1, 1200.00, 12,
            "11:22:33:44:55:66", "490154203237518"
        );
        ec2.calcularCostoFinal();
        System.out.println("Equipo Celular 2: " + ec2);
 
    }
}