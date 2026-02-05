import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do
        {
            System.out.println("1. Cuenta Bancaria.");
            System.out.println("2. Polimorfismo con Empleados");
            System.out.println("3. Ocultamiento de Atributos");
            System.out.println("4. Arrays y Referencias");
            System.out.println("0. Salir");
            System.out.println("Cual opcion eliges");
            opcion = sc.nextInt();



            switch (opcion) {
                case 1:
                    CuentaBancaria.ejecutar();
                    break;
                case 2:
                    Empelados.ejecutar();
                    break;
                case 3:
                    Ocultamiento.ejecutar();
                    break;
                case 4:
                    Arrays.ejecutar();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema... ");
                    break;
                default:
                    System.out.println("No es una opcion valida ");
                    break;
            }
        }while(opcion != 0);
        sc.close();
    }
}
class Empelados {
    public static void ejecutar(){
        EmpleadoFijo e1 = new EmpleadoFijo(40000);
        EmpleadoHora e2 = new EmpleadoHora(100, 200);

        System.out.println("Salario del empelado fijo: " + e1.calcularSalario());
        System.out.println("Salario del empelado por hora: " + e2.calcularSalario());
    }
}

class A {
    private int x = 10;

    public int getX(){
        return x;
    }

    public void setX(int x){
        this.x = x;
    }
}

class B extends A{
    private int x = 20;

    public int getXB(){
        return x;
    }

    public void setXB(int x){
        this.x = x;
    }
}

class Ocultamiento{
    public static void ejecutar () {
        A obj = new B();
        System.out.println("Valor de x (A)" + obj.getX());
    }
}
class Arrays {
    public static void ejecutar(){
        int [] a1 = {1, 2, 3, 4, 5};
        int [] a2 = a1;

        a2[0] = 80;
        System.out.println("Contenido del primer array: ");
        for(int n: a1){
            System.out.println(n + " ");
        }
        System.out.println();
    }
}