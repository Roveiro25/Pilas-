import java.util.Scanner;
import java.util.Stack;

public class Metodo {
    Scanner sc = new Scanner(System.in);
    public int ValidarEntero(Scanner sc){
       
        while (!sc.hasNextInt()) {
            System.out.println("Por favor digite un caracter numerico");
            sc.nextLine();
            
        }
        return sc.nextInt();
    }
    public Double ValidarDecimal(Scanner sc){
        while (!sc.hasNextDouble()) {
            System.out.println("por favor digite un caracter numerico");
            sc.nextLine();
            
        }
        return sc.nextDouble();
    }
    public int ValidarRango(int n1, int n2, int numero){
        Metodo m = new Metodo();
        while (numero < n1 || numero > n2) {
            System.out.println("por favor ingrese una opcion entre: " + n1 + " y " + n2 );
            numero = m.ValidarEntero(sc);
            
        }
        return numero;
    }
    public Stack<Integer> LlenarPila(Stack<Integer> p){
        Metodo m = new Metodo();
        boolean continuar =  true;
        int n = 0, opt = 0;
        while (continuar) {
            System.out.println("Ingrese el numero: ");
            n = m.ValidarEntero(sc);
            p.push(n);
            System.out.println("Desea agregar mas registros 1= si , 2) no");
            opt = m.ValidarEntero(sc);
            opt = m.ValidarRango( 1,  2, opt);
            if (opt == 2) {
                continuar = false;
            }


            
        }
        return p;

        
    }
    public void MostrarPila(Stack<Integer> p){
        System.out.println(p);
    }
}
