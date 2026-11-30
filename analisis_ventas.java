import java.util.Scanner;

public class analisis_ventas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dias, superiores = 0;
        double[] ventas;
        int diaMayor = -1;
        double total = 0, promedio=0, mayorVenta = 0;
        System.out.println("¿Cuantos dias vas a registrar(5-10)?");
        dias = sc.nextInt();
        if(dias >= 5 && dias <=10){
            ventas = new double[dias];
            System.out.println("¿Cuales han sido las ventas?");
            for(int i = 0; i < dias; i++){
                ventas[i] = sc.nextDouble();
                if(ventas[i] <0){
                    System.out.println("Tiene que ser un numero positivo");
                    i--;
                }else{
                    total = total + ventas[i];
                    
                    if(ventas[i]> 1000){
                        superiores += 1;
                    }
                    if(ventas[i]> mayorVenta){
                        mayorVenta = ventas[i];
                        diaMayor = i+1;
                    }
                }
            }
        promedio = total / dias;
        System.out.println("Fueron "+ dias+ " dias, el total de ventas fue de $"+total+".");
        System.out.println("Los dias superiores a $1k fueron : "+ superiores+" dias.");
        System.out.println("La mayor venta fue $"+mayorVenta+" el dia "+ diaMayor+" y el promedio fue de $"+promedio+".");
        }else{
            System.out.println("Tiene que ser entre 5-10 dias.");
        }
        sc.close();
    }
}
