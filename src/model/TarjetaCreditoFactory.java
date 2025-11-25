
package model;

public class TarjetaCreditoFactory extends PagoFactory{

    @Override
    public pago crearPago() {
        return new pagoTarjetaCredito();
    }
    
}
