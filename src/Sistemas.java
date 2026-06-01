import java.util.ArrayList;
import java.util.Scanner;

public class Sistemas {

    private ArrayList<Electrodomesticos> electrodomesticos = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);


    public void menu(){
        int opc = 0;

        while(opc!=4){
            System.out.println("\n==========MENU PRINCIPAL=========");
            System.out.println("Agregar Electrodomestico");
            System.out.println("Mostrar Electrodomesticos");
            System.out.println("Eliminar Electrodomestico");
            System.out.println("Salir");
            System.out.print(">>");
            opc = sc.nextInt();
            sc.nextLine();

            switch (opc){
                case 1:menuAgregarElectrodomesticos();
                break;
                case 2:mostrarElectrodomesticos();
                break;
                case 3:eliminarElectrodomesticos();
                break;
            }
        }
    }

    private void menuAgregarElectrodomesticos(){
        System.out.println("Elija Electrodomestico");
        System.out.println("1. Lavadora");
        System.out.println("2. Refrigeradora");
        System.out.println("3. MicroOndas");
        System.out.print(">>");
        int opc = sc.nextInt();
        sc.nextLine();

        switch (opc){

            case 1: agregarLavadora();
            break;
            case 2: agregarRefrigerador();
            break;
            case 3: agregarMicroOndas();
            break;
            default:
                System.out.println("Numero invalido");
        }
    }

    private void agregarLavadora(){
        System.out.print("Marca: ");
        String marca = sc.next();
        System.out.print("Modelo: ");
        String modelo = sc.next();
        System.out.print("Consumo Energetico: ");
        double  consumoEnergetico = sc.nextDouble();
        System.out.print("Peso en Kg: ");
        double pesoKg = sc.nextDouble();
        System.out.print("Esta encendido (true/false): ");
        boolean estaEncendido = sc.nextBoolean();
        System.out.print("Capacidad en Kg: ");
        double capacidadKg = sc.nextDouble();
        System.out.print("Velocidad Centrifuja: ");
        int  velocidadCentrifuja = sc.nextInt();

        Lavadora lav = new Lavadora(marca,modelo,consumoEnergetico,pesoKg,estaEncendido,capacidadKg,velocidadCentrifuja);
        electrodomesticos.add(lav);
        System.out.println("Lavadora agregada");
    }

    private void agregarRefrigerador(){
        System.out.print("Marca: ");
        String marca = sc.next();
        System.out.print("Modelo: ");
        String modelo = sc.next();
        System.out.print("Consumo Energetico: ");
        double  consumoEnergetico = sc.nextDouble();
        System.out.print("Peso en Kg: ");
        double pesoKg = sc.nextDouble();
        System.out.print("Esta encendido (true/false): ");
        boolean estaEncendido = sc.nextBoolean();
        System.out.print("Capacidad en Litros: ");
        double capacidadLitros = sc.nextDouble();
        System.out.print("Temperatura en C: ");
        double temperaturaC = sc.nextDouble();

        Refrigerador ref = new Refrigerador(marca,modelo,consumoEnergetico,pesoKg,estaEncendido, capacidadLitros,temperaturaC);
        electrodomesticos.add(ref);
        System.out.println("Refrigerador agregado");
    }


    private void agregarMicroOndas(){
        System.out.print("Marca: ");
        String marca = sc.next();
        System.out.print("Modelo: ");
        String modelo = sc.next();
        System.out.print("Consumo Energetico: ");
        double  consumoEnergetico = sc.nextDouble();
        System.out.print("Peso en Kg: ");
        double pesoKg = sc.nextDouble();
        System.out.print("Esta encendido (true/false): ");
        boolean estaEncendido = sc.nextBoolean();
        System.out.print("Potencia en Watts: ");
        int potenciaWatts = sc.nextInt();
        System.out.print("Tiene Grill? (true/false): )");
        boolean tieneGrill = sc.nextBoolean();

        MicroOndas micro = new MicroOndas(marca,modelo,consumoEnergetico,pesoKg,estaEncendido,potenciaWatts,tieneGrill);
        electrodomesticos.add(micro);
        System.out.println("MicroOndas agregado");
    }

    private void mostrarElectrodomesticos(){
        if (electrodomesticos.size()==0){
            System.out.println("No hay Electrodomestico");
        }else{
            System.out.println("\n=========ELECTRODOMESTICOS==========");
            for(int i=0; i<electrodomesticos.size(); i++){
                System.out.println("["+i+"]"+electrodomesticos.get(i).toString());
                System.out.println("Costo Mensual: "+ electrodomesticos.get(i).calcularCostoMensual(150));
                System.out.println("Eficiencia: "+ electrodomesticos.get(i).calcularEficiencia());
            }
        }

    }

    private void eliminarElectrodomesticos(){
        if (electrodomesticos.size()==0){
            System.out.println("No hay Electrodomestico");
        }else {
            mostrarElectrodomesticos();
            System.out.println("Ingrese el numero de Electrodomestico");
            int indice = sc.nextInt();
            sc.nextLine();
            if (indice >=0 && indice< electrodomesticos.size()){
                System.out.println("Electrodomestico eliminado: " +electrodomesticos.get(indice).getMarca());
                electrodomesticos.remove(indice);
            }else  {
                System.out.println("numero Invalido");
            }
        }

    }

}
