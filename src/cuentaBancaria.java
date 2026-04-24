import java.util.ArrayList;

public class cuentaBancaria
{
    private String nombreCliente;
    private String numeroCuenta;
    private double saldo;
    private ArrayList<String> historial;

    public cuentaBancaria(String nombreCliente, String numeroCuenta, double saldoInicial)
    {
        this.nombreCliente = nombreCliente;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
        this.historial = new ArrayList<>();

        historial.add("Cuenta creada con saldo inicial: " + saldoInicial);
    }

    public String getNumeroCuenta()
    {
        return numeroCuenta;
    }

    public String getNombreCliente()
    {
        return nombreCliente;
    }

    public double consultarSaldo()
    {
        return saldo;
    }

    public void depositar(double monto)
    {
        if (monto > 0)
        {
            saldo += monto;
            historial.add("Depósito: +" + monto);
        }
    }

    public boolean retirar(double monto)
    {
        if (monto > 0 && monto <= saldo)
        {
            saldo -= monto;
            historial.add("Retiro: -" + monto);
            return true;
        }
        return false;
    }

    public boolean transferir(cuentaBancaria destino, double monto)
    {
        if (retirar(monto))
        {
            destino.depositar(monto);
            historial.add("Transferencia enviada a " + destino.numeroCuenta + ": -" + monto);
            destino.historial.add("Transferencia recibida de " + this.numeroCuenta + ": +" + monto);
            return true;
        }
        return false;
    }

    public void mostrarHistorial()
    {
        System.out.println("Historial de " + numeroCuenta + ":");
        for (String movimiento : historial)
        {
            System.out.println("- " + movimiento);
        }
    }
}
