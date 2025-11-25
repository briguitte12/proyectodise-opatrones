
package model;

public class NotificacionWhatsApp implements Notificacion {

    @Override
    public void enviar(String mensaje, Cliente cliente) {
         System.out.println("Enviando mensaje por WhatsApp al numero "+cliente.getNombre()+" el siguiente mensaje "+mensaje);
    }   
}
