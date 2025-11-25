
package model;

public class pagoPaypal implements pago {

    @Override
    public void pago(double monto, Cliente cliente) {
        System.out.println("Pagando el monto de "+monto+" con PayPal");
    }
    
}
