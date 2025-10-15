package Test;

import Main.PrimerEjercicio.CuentaBancaria;
import Main.PrimerEjercicio.SaldoInsuficienteException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class CuentaBancariaTest {

    @Test
    void retirarConSaldoInsuficienteDevuelveError() {
        CuentaBancaria cuenta = CuentaBancaria.builder()
                .numeroCuenta(1L)
                .saldo(0)
                .build();

        cuenta.depositar(1000);
        cuenta.retirar(800);


    }



//    @Test
//    public void retirarConSaldoInsuficienteTest() throws saldoInsuficienteException {
//        CuentaBancaria cuenta = CuentaBancaria.builder()
//                .numeroCuenta(1L)
//                .saldo(0)
//                .build();
//        cuenta.depositar(100);
//        cuenta.retirar(800);
//    }


    //El test es exitoso si encuentra un error del tipo que busco, o sea, que no tiene saldo
    @Test
    public void retirarConSaldoInsuficienteTest() throws SaldoInsuficienteException {
        CuentaBancaria cuentaSinFondos= CuentaBancaria.builder()
                .numeroCuenta(1L)
                .saldo(0)
                .build();
        SaldoInsuficienteException pagoExcepcion = Assertions.assertThrows(SaldoInsuficienteException.class, () -> {
            cuentaSinFondos.retirar(1500);

        });
        pagoExcepcion.getMessage();
        System.out.println(pagoExcepcion.getMessage());
        System.out.println("El saldo de la cuenta es de: " + cuentaSinFondos.getSaldo());


    }
    //En este test no tira error porque ahora si tiene saldo
    @Test
    public void retirarConSaldoSuficienteTest() throws SaldoInsuficienteException {
        CuentaBancaria cuentaSinFondos= CuentaBancaria.builder()
                .numeroCuenta(1L)
                .saldo(1000000)
                .build();
        SaldoInsuficienteException pagoExcepcion = Assertions.assertThrows(SaldoInsuficienteException.class, () -> {
            cuentaSinFondos.retirar(1500);

        });
        pagoExcepcion.getMessage();
        System.out.println(pagoExcepcion.getMessage());
        System.out.println("El saldo de la cuenta es de: " + cuentaSinFondos.getSaldo());


    }


    @Test
    public void testValoresNulos() throws NullPointerException {
        CuentaBancaria cuentaSinFondos= CuentaBancaria.builder()
                .numeroCuenta(1L)
                .build();
        NullPointerException pagoExcepcion = Assertions.assertThrows(NullPointerException.class, () -> {
            cuentaSinFondos.getTarjetasAsociadas().add("VISA");

        });
        pagoExcepcion.getMessage();


    }



    @Test
    public void testValoresNoNulos() throws NullPointerException {
        CuentaBancaria cuentaSinFondos= CuentaBancaria.builder()
                .numeroCuenta(1L)
                .saldo(0)
                .tarjetasAsociadas(new ArrayList<>())
                .build();
        NullPointerException pagoExcepcion = Assertions.assertThrows(NullPointerException.class, () -> {
            cuentaSinFondos.getTarjetasAsociadas().add("VISA");

        });
        pagoExcepcion.getMessage();


    }

}
