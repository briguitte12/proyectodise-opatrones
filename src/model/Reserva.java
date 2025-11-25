
package model;

public class Reserva {
    private Cliente cliente;
    private String Habitacion;
    private String Spa;
    private String piscina;
    private String desayuno;
    private String traslado;
    private String conserjeria;
    private String parking;
    private String WiFi;
    private String promociones;

    private Reserva(Builder builder) {
        this.cliente = cliente;
        this.Habitacion = Habitacion;
        this.Spa = Spa;
        this.piscina = piscina;
        this.desayuno = desayuno;
        this.traslado = traslado;
        this.conserjeria = conserjeria;
        this.parking = parking;
        this.WiFi = WiFi;
        this.promociones = promociones;
    }
    
public static class Builder {
    private Cliente cliente;
    private String Habitacion;
    private String Spa;
    private String piscina;
    private String desayuno;
    private String traslado;
    private String conserjeria;
    private String parking;
    private String WiFi;
    private String promociones;    
    
        public Builder setCliente(Cliente cliente){
            this.cliente=cliente;
            return this;
        }

        public Builder setHabitacion(String Habitacion) {
            this.Habitacion = Habitacion;
            return this;
        }

        public Builder setSpa(String Spa) {
            this.Spa = Spa;
            return this;
        }

        public Builder setPiscina(String piscina) {
            this.piscina = piscina;
            return this;
        }

        public Builder setDesayuno(String desayuno) {
            this.desayuno = desayuno;
            return this;
        }

        public Builder setTraslado(String traslado) {
            this.traslado = traslado;
            return this;
        }

        public Builder setConserjeria(String conserjeria) {
            this.conserjeria = conserjeria;
            return this;
        }

        public Builder setParking(String parking) {
            this.parking = parking;
            return this;
        }

        public Builder setWiFi(String WiFi) {
            this.WiFi = WiFi;
            return this;
        }

        public Builder setPromociones(String promociones) {
            this.promociones = promociones;
            return this;
        }
    
    
    
}
    
}
