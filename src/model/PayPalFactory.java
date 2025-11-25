
package model;

public class PayPalFactory extends PagoFactory {

    @Override
    public pago crearPago() {
        return new pagoPaypal();
    }
    
}
