
package model;

public class pagoTarjetaCredito implements pago {

    @Override
    public void pago(double monto, Cliente cliente) {
        System.out.println("Pagando el monto de: "+monto+" con tarjeta de credito de "+cliente);
    }
    
}
