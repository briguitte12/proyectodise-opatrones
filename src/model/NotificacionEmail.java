
package model;

public class NotificacionEmail implements Notificacion{

    @Override
    public void enviar(String mensaje, Cliente cliente) {
        System.out.println("Enviando Email a "+cliente.getNombre()+". Mensaje: "+mensaje);
    } 
}
