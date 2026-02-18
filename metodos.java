import java.util.*;
public class metodos {
    public static int registrar(objFastfood[]comidas, int contador, Scanner sc)
    {
        
        if (contador < comidas.length) {
                            System.out.print("Tipo de comida: ");
                            String tipoComida = sc.nextLine();
sc.next();
                            System.out.print("Tamaño: ");
                            String tamaño = sc.nextLine();
sc.next();
                            System.out.print("descripcion: ");
                            String descripcion = sc.nextLine();
sc.next();
                            System.out.print("descripcion: ");
                            double precio = sc.nextDouble();
sc.next();
                            comidas[contador] = new objFastfood(tipoComida, tamaño, descripcion, precio);
                            contador ++;
                        } else{
                            System.out.println("Vector lleno");
                        }
                        return contador;
    }

    public static void buscar(objFastfood[]comidas, int contador, Scanner sc)
    {
        System.out.print("Buscar tipo de comida: ");
        String buscar = sc.nextLine();

        boolean encontrado = false;

        for(int i=0;i<contador;i++)
        {
            if (comidas[i].getTipoComida().equalsIgnoreCase(buscar)) {
                
            }
        }
    }
}
