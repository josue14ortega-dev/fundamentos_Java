import java.util.Scanner;

public class cine {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        boolean[] cine = new boolean[10];
        int usuario;
        String opcion1, opcion2;
        boolean regresar = true;
        
        System.out.println("Hay 10 asientos.");
        System.out.println("¿Que asiento quieres?");
        while(regresar){
            usuario = sc.nextInt();
            sc.nextLine();
            if(usuario <=10 && usuario>=1){
                if(cine[usuario-1] == false){
                    System.out.println("El asiento esta disponible ¿Lo quiere reservar?(Si/No)");
                    opcion1 = sc.nextLine();
                    if(opcion1.equalsIgnoreCase("si")){
                        cine[usuario-1] = true;
                        System.out.println("Asiento "+ usuario+ " reservado.");
                        System.out.println("¿Quieres registrar algun otro asiento?(Si/No)");
                        opcion2 = sc.nextLine();
                        if(opcion2.equalsIgnoreCase("si")){
                            regresar = true;
                            System.out.println("Selecione el asiento.");
                            
                        }else{
                            regresar = false;
                            System.out.println("Saliendo");
                        }
                    }else if(opcion1.equalsIgnoreCase("no")){
                        regresar = true;
                        System.out.println("Ingrese otro asiento");
                    }
                }else{
                    System.out.println("Este asiento ya esta ocupado. Seleccione otro asiento.");
                }
            
            
        }else{
            System.out.println("Tiene que ser un numero entre 1-10");
        }
        
        
    }  
    double canOcupados = 0;
    int canDesocupados = 10;
     
    for(int i =0; i < cine.length; i++){
        if(cine[i] == true){
            canOcupados +=1;
            canDesocupados -=1;
        }
    }
            
     
        
        System.out.println("Asientos ocupados: "+canOcupados+" asientos.");
        System.out.println("Asientos desocupados: "+canDesocupados+ " asientos");
        System.out.println("%"+((canOcupados/10)*100)+" ocupados");   
        
        sc.close();
    }
}
