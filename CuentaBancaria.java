

public class CuentaBancaria {

    private double saldo;
    private String numeroCuenta;

    public CuentaBancaria(String numeroCuenta, double saldoInicial){
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public double getSaldo(){
        return saldo;
    }

    public String getNumeroCuenta(){
        return numeroCuenta;
    }

    public void setSaldo(double saldo){
        if(saldo >= 0){
            this.saldo = saldo;
        }
        
    }

    public void setNumeroCuenta(String numeroCuenta){
        this.numeroCuenta = numeroCuenta;
    }


    public void depositar(double monto){
        if(monto > 0){
            saldo += monto;
        }
    }

    public void retirar (double monto){
        if (monto > 0 && monto <= saldo){
            saldo -= monto;
        }
    }

    public static void ejecutar(){
        CuentaBancaria c = new CuentaBancaria("001", 1000);
        c.depositar(500);
        c.retirar(200);
        System.out.println("saldo: " + c.getSaldo());
    }
}
