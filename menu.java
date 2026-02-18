import java.util.*;
public class menu {
    public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
        objFastfood[] comidas = new objFastfood[10];
        int opcion; 
        int contador = 0;
            do{
                System.out.println("____MENU____");
                System.out.println("1. Registrar pedido");
                System.out.println("2. Buscar pedido");
                System.out.println("3. Modificar pedido");
                System.out.println("4. Registrar");
                System.out.println("5. Salir");
                System.out.print("Seleccione una opcion: ");
                opcion = sc.nextInt();

                switch (opcion) {
                    case 1:
                        
                        break;
                
                    default:
                        break;
                }
            }while(opcion != 5);
    }
    
    }
}
