
package model;

public class pagoCrypto implements pago {

    @Override
    public void pago(double monto, Cliente cliente) {
        System.out.println("Realizando el pago de "+monto+" a travez de criptomonedas.");
    }
    
}
