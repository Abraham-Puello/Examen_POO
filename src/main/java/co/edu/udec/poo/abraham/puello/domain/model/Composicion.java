package co.edu.udec.poo.abraham.puello.domain.model;

public class Composicion {
    private final ConstituyenteQuimico constituyente;
    private final double cantidad;
    public Composicion(ConstituyenteQuimico constituyente,double cantidad){
        if(cantidad<=0) throw new IllegalArgumentException("La cantidad debe ser positiva.");
        this.constituyente=constituyente;this.cantidad=cantidad;
    }
    public ConstituyenteQuimico getConstituyente(){return constituyente;}
    @Override public String toString(){return constituyente+" | cantidad: "+cantidad+" "+constituyente.getUnidad();}
}
