
package model;

public class NotificacionSMS implements Notificacion {

    @Override
    public void enviar(String mensaje, Cliente cliente) {
        System.out.println("Enviando SMS al numero de celular "+cliente.getNumeroCelular()+" el siguiente mensaje: "+mensaje);
    }
}
