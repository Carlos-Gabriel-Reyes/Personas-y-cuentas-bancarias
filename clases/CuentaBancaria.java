package clases;
import java.util.ArrayList;
public class CuentaBancaria {
    private double saldo;
    private final int numeroCuenta; 
    private final Persona titular;  
    private final static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();
    
    public CuentaBancaria(double saldoInicial, Persona titular) {
        this.saldo = saldoInicial;
        this.titular = titular;
        this.numeroCuenta = generarNumeroCuenta();
        
    }
    public void registrarCuenta (){
        listaDeCuentasBancarias.add(this);
    }
    // Método para generar numero de cuenta aleatorio de 6 dígitos
    private int generarNumeroCuenta() {
        return (int)(Math.random() * 900000) + 100000;
    }

    public double getSaldo() {
        return saldo;
    }

    public Persona getTitular() {
        return titular;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public static ArrayList<CuentaBancaria> getListaDeCuentasBancarias() {
        return listaDeCuentasBancarias;
    }

    // Métodos adicionales que podrías implementar
    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
        }
    }

    public boolean retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            this.saldo -= monto;
            return true;
        }
        return false;
    }

    public void mostrarInformacion() {
        System.out.println("Cuenta Nº: " + numeroCuenta);
        System.out.println("Titular: " + titular.getnombre());
        System.out.println("Saldo: $" + saldo);
    }
    
    public static void imprimeInformacionDeTodasLasCuentas() {
    System.out.println("Informacion de todaas las cuentas:");
    for (CuentaBancaria cuenta : listaDeCuentasBancarias) {
        cuenta.mostrarInformacion();
    }
    }
}