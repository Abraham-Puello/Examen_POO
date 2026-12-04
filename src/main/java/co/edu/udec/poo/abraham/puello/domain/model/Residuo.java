package co.edu.udec.poo.abraham.puello.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Residuo {
    private final Productor productor;
    private final String codigo, tipo;
    private final double cantidadKg;
    private final LocalDate fechaGeneracion;
    private final Envase envase;
    private final List<Composicion> composicion=new ArrayList<>();
    public Residuo(Productor productor,String codigo,String tipo,double cantidadKg,LocalDate fechaGeneracion,Envase envase){
        if(cantidadKg<=0) throw new IllegalArgumentException("La cantidad debe ser positiva.");
        this.productor=productor;this.codigo=codigo;this.tipo=tipo;this.cantidadKg=cantidadKg;
        this.fechaGeneracion=fechaGeneracion;this.envase=envase;
    }
    public Productor getProductor(){return productor;}
    public String getCodigo(){return codigo;}
    public double getCantidadKg(){return cantidadKg;}
    public LocalDate getFechaGeneracion(){return fechaGeneracion;}
    public Envase getEnvase(){return envase;}
    public List<Composicion> getComposicion(){return Collections.unmodifiableList(composicion);}
    public void agregarConstituyente(ConstituyenteQuimico c,double cantidad){
        for(Composicion item:composicion) if(item.getConstituyente().getId()==c.getId())
            throw new IllegalArgumentException("Ese constituyente ya está en el residuo.");
        composicion.add(new Composicion(c,cantidad));
    }
    @Override public String toString(){return "Residuo "+codigo+" | productor: "+productor.getNombre()+" (#"+productor.getId()+") | "+tipo+" | "+cantidadKg+" kg | fecha: "+fechaGeneracion+" | "+envase;}
}
