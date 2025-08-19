import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scannerOpcion = new Scanner(System.in);
        Scanner scannerValor = new Scanner(System.in);
        ConsultaMoneda consultor = new ConsultaMoneda();
        String menuString =
                """
                **********************************************************
                Sea bienvenido/a al Conversor de Moneda =]
                
                1)Dolar =>> Peso argentino
                2)Peso argentino =>> Dolar
                3)Dolar =>> Real Brasileño
                4)Real brasileño =>> Dolar
                5)Dolar =>> Peso colombiano
                6)Peso colombiano =>> Dolar
                7)Salir
                
                Elija una opcion válida:
                ************************************************************
                """;

        String valorString = "Ingrese el valor que desea convertir: ";

        boolean menu = true;
        int opcion;
        while(menu){
            String origenMoneda = "";
            String destinoMoneda = "";
            System.out.println(menuString);
            opcion = scannerOpcion.nextInt();
            if (opcion == 7){
                System.out.println("Gracias por usar la aplicacion");
                break;}

            System.out.println(valorString);
            double cantidadMoneda = scannerValor.nextDouble();;

            switch (opcion){
                case 1:
                    origenMoneda = "USD";
                    destinoMoneda = "ARS";
                    break;
                case 2:
                    origenMoneda = "ARS";
                    destinoMoneda = "USD";
                    break;
                case 3:
                    origenMoneda = "USD";
                    destinoMoneda = "BRL";
                    break;
                case 4:
                    origenMoneda = "BRL";
                    destinoMoneda = "USD";
                    break;
                case 5:
                    origenMoneda = "USD";
                    destinoMoneda = "COP";
                    break;
                case 6:
                    origenMoneda = "COP";
                    destinoMoneda = "USD";
                    break;
            }
                Moneda moneda = consultor.buscarMoneda(origenMoneda, destinoMoneda, cantidadMoneda);
                MonedaClase monedaClase = new MonedaClase(moneda, cantidadMoneda);
                System.out.println(monedaClase);
        }
        scannerValor.close();
        scannerOpcion.close();
    }
}