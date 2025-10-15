package Main.PrimerEjercicio;

import lombok.*;

import java.util.ArrayList;

@Getter
@Setter
@Builder
public class CuentaBancaria {
    private Long numeroCuenta;
    private float saldo;
    private ArrayList<String> tarjetasAsociadas;

    public void depositar(float monto){
        saldo += monto;
        System.out.println("Se deposito " + monto+" el saldo actual es de "+ saldo);
    }
    public void retirar(float monto){

            if (saldo >= monto){
                saldo -= monto;
                System.out.println("Se retiro: " + monto+" el saldo actual es de "+ saldo);

            }else{
                throw new SaldoInsuficienteException("El saldo es insuficiente para la operacion actual");

            }




    }

}
