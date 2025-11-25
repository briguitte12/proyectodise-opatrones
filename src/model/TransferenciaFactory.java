
package model;

public class TransferenciaFactory extends PagoFactory{

    @Override
    public pago crearPago() {
        return new pagoTransferencia();
    }
    
}
