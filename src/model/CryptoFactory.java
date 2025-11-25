
package model;

public class CryptoFactory extends PagoFactory{

    @Override
    public pago crearPago() {
        return new pagoCrypto();
    }
    
}
