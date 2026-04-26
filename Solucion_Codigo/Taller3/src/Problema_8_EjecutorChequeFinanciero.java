class ChequeFinanciero {
    public String nombreBanco;
    private String nombreCliente;
    private double valorCheque;
    private double comisionBanco;
    public ChequeFinanciero() {}
    public ChequeFinanciero(String nombreBanco, String nombreCliente, double valorCheque) {
        this.nombreBanco = nombreBanco;
        this.nombreCliente = nombreCliente;
        this.valorCheque = valorCheque;
    }
    public double calcularComision() {
        this.comisionBanco = this.valorCheque * 0.00003;
        return this.comisionBanco;
    }
    @Override
    public String toString() {
        return "ChequeFinanciero{" + "nombreBanco=" + nombreBanco + ", nombreCliente=" + nombreCliente + ", valorCheque=" + valorCheque + ", comisionBanco=" + comisionBanco + '}';
    }
}
public class Problema_8_EjecutorChequeFinanciero {
    public static void main(String[] args) {
        //aleatorios entre 100.00 y 5000.00
        double valor1 = Math.round((100 + Math.random() * 4900) * 100.0) / 100.0;
        double valor2 = Math.round((100 + Math.random() * 4900) * 100.0) / 100.0;
        ChequeFinanciero ch1 = new ChequeFinanciero("Banco Pichincha", "Luis Morales", valor1);
        ch1.calcularComision();
        System.out.println("Cheque 1: " + ch1);
        ChequeFinanciero ch2 = new ChequeFinanciero("Banco Guayaquil", "Sofia Vargas", valor2);
        ch2.calcularComision();
        System.out.println("Cheque 2: " + ch2);
    }
}