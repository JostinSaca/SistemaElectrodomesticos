public class Lavadora extends Electrodomesticos{

    private double capacidadKg;
    private int velocidadCentrifuja;

    public Lavadora(String marca, String modelo, double consumoEnergetico, double pesoKg, boolean estaEncendido,
                    double capacidadKg, int velocidadCentrifuja) {
        super(marca, modelo, consumoEnergetico, pesoKg, estaEncendido);

        this.capacidadKg = capacidadKg;
        this.velocidadCentrifuja = velocidadCentrifuja;

    }

    @Override
    public double calcularCostoMensual(double horas) {
        return getConsumoEnergetico() * horas * 0.14;
    }

    @Override
    public double calcularEficiencia() {
        return  capacidadKg/getConsumoEnergetico();
    }


}
