public abstract class  Electrodomesticos {

    private String marca;
    private String modelo;
    private double consumoEnergetico;
    private double pesoKg;
    private boolean estaEncendido;

    public Electrodomesticos(String marca, String modelo, double consumoEnergetico, double pesoKg, boolean estaEncendido) {
        this.marca = marca;
        this.modelo = modelo;
        this.consumoEnergetico = consumoEnergetico;
        this.pesoKg = pesoKg;
        this.estaEncendido = estaEncendido;
    }

    public abstract double calcularCostoMensual(double horas);
    public abstract double calcularEficiencia();

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getConsumoEnergetico() {
        return consumoEnergetico;
    }

    public void setConsumoEnergetico(double consumoEnergetico) {
        this.consumoEnergetico = consumoEnergetico;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public boolean isEstaEncendido() {
        return estaEncendido;
    }

    public void setEstaEncendido(boolean estaEncendido) {
        this.estaEncendido = estaEncendido;
    }

    @Override public String toString(){
        return  '\n'+"marca:" + marca +
                '\n'+ "modelo:" +modelo +
                '\n' + "consumo Energetico: " +consumoEnergetico +
                '\n' + "Peso en kg: " +pesoKg +
                '\n' + "Esta encendido: "+estaEncendido +'\n';
    }
}
