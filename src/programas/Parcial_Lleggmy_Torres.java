package programas;

/**
 *
 * @author lleck
 */
import java.util.Scanner;
public class Parcial_Lleggmy_Torres {

    public static void main(String[] args) {
        //Declaracion de variables
        String empleado;
        double ht, th, sb, d, sn;
        //creando el objeto lectura
        Scanner lectura=new Scanner(System.in);
        //entrada de datos
        System.out.print("Nombre de empleado: ");
        empleado=lectura.next();
        System.out.print("Horas trabajadas: ");
        ht=lectura.nextDouble();
        System.out.print("Tarifa por hora: ");
        th=lectura.nextDouble();
        //proceso de datos
        sb=ht*th;
        d=sb*0.13;
        sn=sb-d;
        //salida de datos
        System.out.println("Sueldo bruto:" +sb);
        System.out.println("Descuento:" +d);
        System.out.println("Sueldo neto:" +sn);
        
    }//fin del metodo
    
}//fin del programa
