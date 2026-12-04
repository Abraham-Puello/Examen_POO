package co.edu.udec.poo.abraham.puello.domain;

import co.edu.udec.poo.abraham.puello.domain.model.*;
import java.time.LocalDate;
import java.util.*;

public class GestionResiduos {
    private final List<Productor> productores=new ArrayList<>();
    private final List<ConstituyenteQuimico> constituyentes=new ArrayList<>();
    private final List<Envase> envases=new ArrayList<>();
    private final List<Residuo> residuos=new ArrayList<>();
    private final List<Destino> destinos=new ArrayList<>();
    private final List<Transportista> transportistas=new ArrayList<>();
    private final List<Traslado> traslados=new ArrayList<>();
    private final List<Tratamiento> tratamientos=new ArrayList<>();

    private static <T> T buscar(List<T> lista,java.util.function.ToIntFunction<T> id,int valor,String etiqueta){
        return lista.stream().filter(x->id.applyAsInt(x)==valor).findFirst()
            .orElseThrow(()->new IllegalArgumentException(etiqueta+" no encontrado: "+valor));
    }
    private static void nuevoId(boolean usado,String nombre){if(usado)throw new IllegalArgumentException(nombre+" ya existe.");}
    public Productor productor(int id){return buscar(productores,Productor::getId,id,"Productor");}
    public ConstituyenteQuimico constituyente(int id){return buscar(constituyentes,ConstituyenteQuimico::getId,id,"Constituyente");}
    public Envase envase(int id){return buscar(envases,Envase::getId,id,"Envase");}
    public Destino destino(int id){return buscar(destinos,Destino::getId,id,"Destino");}
    public Transportista transportista(int id){return buscar(transportistas,Transportista::getId,id,"Transportista");}
    public Traslado traslado(int id){return buscar(traslados,Traslado::getId,id,"Traslado");}
    public Residuo residuo(int productorId,String codigo){return residuos.stream()
        .filter(r->r.getProductor().getId()==productorId&&r.getCodigo().equalsIgnoreCase(codigo))
        .findFirst().orElseThrow(()->new IllegalArgumentException("No existe ese código para ese productor."));}
    public void agregarProductor(int id,String nombre,String direccion,String actividad){nuevoId(productores.stream().anyMatch(p->p.getId()==id),"Productor");productores.add(new Productor(id,nombre,direccion,actividad));}
    public void agregarConstituyente(int id,String nombre,String unidad){nuevoId(constituyentes.stream().anyMatch(c->c.getId()==id),"Constituyente");constituyentes.add(new ConstituyenteQuimico(id,nombre,unidad));}
    public void agregarEnvase(int id,String tipo,String estado){nuevoId(envases.stream().anyMatch(e->e.getId()==id),"Envase");envases.add(new Envase(id,tipo,estado));}
    public void agregarDestino(int id,String nombre,String direccion,String tipo){nuevoId(destinos.stream().anyMatch(d->d.getId()==id),"Destino");destinos.add(new Destino(id,nombre,direccion,tipo));}
    public void agregarTransportista(int id,String nombre,String servicio){nuevoId(transportistas.stream().anyMatch(t->t.getId()==id),"Transportista");transportistas.add(new Transportista(id,nombre,servicio));}
    public void agregarResiduo(int productorId,String codigo,String tipo,double kg,LocalDate fecha,int envaseId){
        Productor p=productor(productorId);Envase e=envase(envaseId);
        if(residuos.stream().anyMatch(r->r.getProductor().getId()==productorId&&r.getCodigo().equalsIgnoreCase(codigo)))
            throw new IllegalArgumentException("El código ya existe para este productor.");
        residuos.add(new Residuo(p,codigo,tipo,kg,fecha,e));
    }
    public void agregarComposicion(int productorId,String codigo,int constituyenteId,double cantidad){residuo(productorId,codigo).agregarConstituyente(constituyente(constituyenteId),cantidad);}
    public double disponible(Residuo r){
        return r.getCantidadKg()-traslados.stream().filter(t->t.getResiduo()==r).mapToDouble(Traslado::getCantidadKg).sum();
    }
    public void agregarTraslado(int id,int productorId,String codigo,int destinoId,double kg,LocalDate fechaSalida){
        nuevoId(traslados.stream().anyMatch(t->t.getId()==id),"Traslado");
        Residuo r=residuo(productorId,codigo);Destino d=destino(destinoId);
        if(kg<=0||kg-disponible(r)>0.000001)throw new IllegalArgumentException("Cantidad inválida; disponible: "+disponible(r)+" kg.");
        if(fechaSalida.isBefore(r.getFechaGeneracion()))throw new IllegalArgumentException("La salida no puede ser anterior a la generación.");
        traslados.add(new Traslado(id,r,d,kg,fechaSalida));
    }
    public void agregarParticipacion(int trasladoId,int transportistaId,String medio,String vehiculo,double km,double costo){
        traslado(trasladoId).agregarParticipacion(new ParticipacionTransporte(transportista(transportistaId),medio,vehiculo,km,costo));
    }
    public void registrarLlegada(int trasladoId,LocalDate fecha){traslado(trasladoId).registrarLlegada(fecha);}
    public void agregarTratamiento(int id,int trasladoId,String tipo,String descripcion,LocalDate fecha){
        nuevoId(tratamientos.stream().anyMatch(t->t.getId()==id),"Tratamiento");
        tratamientos.add(new Tratamiento(id,traslado(trasladoId),tipo,descripcion,fecha));
    }
    public List<Productor> productores(){return Collections.unmodifiableList(productores);}
    public List<ConstituyenteQuimico> constituyentes(){return Collections.unmodifiableList(constituyentes);}
    public List<Envase> envases(){return Collections.unmodifiableList(envases);}
    public List<Residuo> residuos(){return Collections.unmodifiableList(residuos);}
    public List<Destino> destinos(){return Collections.unmodifiableList(destinos);}
    public List<Transportista> transportistas(){return Collections.unmodifiableList(transportistas);}
    public List<Traslado> traslados(){return Collections.unmodifiableList(traslados);}
    public List<Tratamiento> tratamientos(){return Collections.unmodifiableList(tratamientos);}
    public String informe(){
        double generado=residuos.stream().mapToDouble(Residuo::getCantidadKg).sum();
        double trasladado=traslados.stream().mapToDouble(Traslado::getCantidadKg).sum();
        double entregado=traslados.stream().filter(t->t.getFechaLlegada()!=null).mapToDouble(Traslado::getCantidadKg).sum();
        return "Productores: "+productores.size()+" | Residuos: "+residuos.size()+" | Traslados: "+traslados.size()
           +" | Tratamientos: "+tratamientos.size()+"\nGenerados: "+generado+" kg | Programados para traslado: "+trasladado
           +" kg | Entregados: "+entregado+" kg";
    }
}
