public class MicroOndas extends Electrodomesticos{

    private int potenciaWatts;
    private boolean tieneGrill;

    public MicroOndas(String marca, String modelo, double consumoEnergetico, double pesoKg, boolean estaEncendido,
                      int potenciaWatts, boolean tieneGrill) {
        super(marca, modelo, consumoEnergetico, pesoKg, estaEncendido);
        this.potenciaWatts = potenciaWatts;
        this.tieneGrill = tieneGrill;

    }

    @Override
    public double calcularCostoMensual(double horas) {
        return getConsumoEnergetico()*horas*0.20;
    }

    @Override
    public double calcularEficiencia() {
        return potenciaWatts/getConsumoEnergetico();
    }
}
