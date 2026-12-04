package co.edu.udec.poo.abraham.puello.domain.model;

public class ParticipacionTransporte {
    private final Transportista transportista;
    private final String medio, vehiculo;
    private final double kilometros, costo;
    public ParticipacionTransporte(Transportista transportista,String medio,String vehiculo,double kilometros,double costo){
        if(kilometros<0||costo<0) throw new IllegalArgumentException("Distancia y costo no pueden ser negativos.");
        this.transportista=transportista;this.medio=medio;this.vehiculo=vehiculo;this.kilometros=kilometros;this.costo=costo;
    }
    public Transportista getTransportista(){return transportista;}
    public double getCosto(){return costo;}
    @Override public String toString(){return transportista+" | medio: "+medio+" | vehículo: "+vehiculo+" | "+kilometros+" km | $"+costo;}
}
