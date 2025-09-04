import clases.CuentaBancaria;
import clases.Persona;

public class Aplicacion {
    public static void main(String[] args) {
        // Crear instancias de Persona
        Persona persona1 = new Persona("Gabriel", 20);
        Persona persona2 = new Persona("Valentina", 21);
        Persona persona3 = new Persona("Tomás", 20);

        // Crear instancias de CuentaBancaria asociadas
        CuentaBancaria cuenta1 = new CuentaBancaria (2000.0, persona1);
        CuentaBancaria cuenta2 = new CuentaBancaria(1500.0, persona2);
        CuentaBancaria cuenta3 = new CuentaBancaria(1000.0, persona3);
        
        cuenta1.registrarCuenta();
        cuenta2.registrarCuenta();
        cuenta3.registrarCuenta();
        
        // Realizar operaciones de depósito y retiro
        cuenta1.depositar(50000);
        cuenta1.retirar(15000);

        cuenta2.depositar(30000);
        cuenta2.retirar(5000);

        cuenta3.depositar(100000);
        cuenta3.retirar(25000);

        // Imprimir saldo actual de cada cuenta
        System.out.println("saldos actuales:");
        System.out.println(persona1.getnombre() + ": $" + cuenta1.getSaldo());
        System.out.println(persona2.getnombre() + ": $" + cuenta2.getSaldo());
        System.out.println(persona3.getnombre() + ": $" + cuenta3.getSaldo());

        // Ejecutar para imprimir informacion completa de lkas cuentas
        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}