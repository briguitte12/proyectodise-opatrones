
package model;

public class pagoTransferencia implements pago {

    @Override
    public void pago(double monto, Cliente cliente) {
        System.out.println("Realizando el pago de "+monto+" por Transferencia Bancaria.");
    }
    
}
