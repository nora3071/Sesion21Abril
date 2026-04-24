import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
    static ArrayList<cuentaBancaria> cuentas = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args)
    {
        int opcion;

        do
        {
            System.out.println("\n--- MENÚ BANCARIO ---");
            System.out.println("1. Crear cuenta");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Transferir");
            System.out.println("5. Consultar saldo");
            System.out.println("6. Ver historial");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion)
            {
                case 1:
                    crearCuenta();
                    break;
                case 2:
                    depositar();
                    break;
                case 3:
                    retirar();
                    break;
                case 4:
                    transferir();
                    break;
                case 5:
                    consultarSaldo();
                    break;
                case 6:
                    verHistorial();
                    break;
            }

        } while (opcion != 0);
    }

    static cuentaBancaria buscarCuenta(String numero)
    {
        for (cuentaBancaria c : cuentas)
        {
            if (c.getNumeroCuenta().equals(numero))
            {
                return c;
            }
        }
        return null;
    }

    static void crearCuenta()
    {
        System.out.print("Nombre del cliente: ");
        String nombre = sc.nextLine();

        System.out.print("Número de cuenta: ");
        String numero = sc.nextLine();

        System.out.print("Saldo inicial: ");
        double saldo = sc.nextDouble();

        cuentas.add(new cuentaBancaria(nombre, numero, saldo));
        System.out.println("Cuenta creada.");
    }

    static void depositar()
    {
        System.out.print("Número de cuenta: ");
        String num = sc.nextLine();

        cuentaBancaria c = buscarCuenta(num);

        if (c != null)
        {
            System.out.print("Monto: ");
            double monto = sc.nextDouble();
            c.depositar(monto);
            System.out.println("Depósito realizado.");
        }
        else
        {
            System.out.println("Cuenta no encontrada.");
        }
    }

    static void retirar()
    {
        System.out.print("Número de cuenta: ");
        String num = sc.nextLine();

        cuentaBancaria c = buscarCuenta(num);

        if (c != null)
        {
            System.out.print("Monto: ");
            double monto = sc.nextDouble();

            if (c.retirar(monto))
                System.out.println("Retiro exitoso.");
            else
                System.out.println("Error en retiro.");
        }
    }

    static void transferir()
    {
        System.out.print("Cuenta origen: ");
        String origen = sc.nextLine();

        System.out.print("Cuenta destino: ");
        String destino = sc.nextLine();

        cuentaBancaria c1 = buscarCuenta(origen);
        cuentaBancaria c2 = buscarCuenta(destino);

        if (c1 != null && c2 != null)
        {
            System.out.print("Monto: ");
            double monto = sc.nextDouble();

            if (c1.transferir(c2, monto))
                System.out.println("Transferencia exitosa.");
            else
                System.out.println("Error en transferencia.");
        }
        else
        {
            System.out.println("Cuenta no encontrada.");
        }
    }

    static void consultarSaldo()
    {
        System.out.print("Número de cuenta: ");
        String num = sc.nextLine();

        cuentaBancaria c = buscarCuenta(num);

        if (c != null)
        {
            System.out.println("Saldo: " + c.consultarSaldo());
        }
    }

    static void verHistorial()
    {
        System.out.print("Número de cuenta: ");
        String num = sc.nextLine();

        cuentaBancaria c = buscarCuenta(num);

        if (c != null)
        {
            c.mostrarHistorial();
        }
    }
}