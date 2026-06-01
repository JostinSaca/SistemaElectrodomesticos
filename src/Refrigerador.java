public class Refrigerador extends Electrodomesticos{

    private double capacidadLitros;
    private double temperaturaC;

    public Refrigerador(String marca, String modelo, double consumoEnergetico, double pesoKg, boolean estaEncendido,
                        double temperaturaC,double capacidadLitros) {
        super(marca, modelo, consumoEnergetico, pesoKg, estaEncendido);

        this.capacidadLitros = capacidadLitros;
        this.temperaturaC = temperaturaC;
    }

    @Override
    public double calcularCostoMensual(double horas) {
        return  getConsumoEnergetico()*horas*0.17;
    }

    @Override
    public double calcularEficiencia() {

        return capacidadLitros/getConsumoEnergetico();
    }
}
