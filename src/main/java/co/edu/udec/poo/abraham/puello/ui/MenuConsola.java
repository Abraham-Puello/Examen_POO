package co.edu.udec.poo.abraham.puello.ui;

import co.edu.udec.poo.abraham.puello.domain.GestionResiduos;
import co.edu.udec.poo.abraham.puello.domain.model.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/** Menú de consola pensado para practicar los registros y revisar los resultados. */
public class MenuConsola {
    private final Scanner teclado=new Scanner(System.in);
    private final GestionResiduos gestion=new GestionResiduos();
    private String texto(String mensaje){
        System.out.print(mensaje+": ");String dato=teclado.nextLine().trim();
        if(dato.isEmpty())throw new IllegalArgumentException("Este dato no puede quedar vacío.");return dato;
    }
    private int numero(String mensaje){return Integer.parseInt(texto(mensaje));}
    private double decimal(String mensaje){return Double.parseDouble(texto(mensaje).replace(",","."));}
    private LocalDate fecha(String mensaje){return LocalDate.parse(texto(mensaje+" (AAAA-MM-DD)"));}
    private void mostrar(String titulo,List<?> lista){
        System.out.println("\n--- "+titulo+" ---");
        if(lista.isEmpty())System.out.println("Todavía no hay registros.");
        else lista.forEach(System.out::println);
    }
    private void registros(){
        System.out.println("\n1 Productor  2 Constituyente  3 Envase  4 Residuo  5 Composición química");
        System.out.println("6 Destino   7 Transportista  8 Traslado  9 Participación transportista");
        System.out.println("10 Registrar llegada  11 Tratamiento");
        int op=numero("Elige el registro");
        switch(op){
            case 1 -> gestion.agregarProductor(numero("ID"),texto("Nombre"),texto("Dirección"),texto("Actividad"));
            case 2 -> gestion.agregarConstituyente(numero("ID"),texto("Nombre químico"),texto("Unidad (g, mg, kg)"));
            case 3 -> gestion.agregarEnvase(numero("ID"),texto("Tipo de envase"),texto("Estado de uso"));
            case 4 -> gestion.agregarResiduo(numero("ID productor"),texto("Código del residuo"),texto("Tipo (sólido/peligroso)"),decimal("Cantidad kg"),fecha("Fecha de generación"),numero("ID envase"));
            case 5 -> gestion.agregarComposicion(numero("ID productor"),texto("Código del residuo"),numero("ID constituyente"),decimal("Cantidad del constituyente"));
            case 6 -> gestion.agregarDestino(numero("ID"),texto("Nombre"),texto("Dirección"),texto("Tipo de destino"));
            case 7 -> gestion.agregarTransportista(numero("ID"),texto("Nombre"),texto("Servicio"));
            case 8 -> gestion.agregarTraslado(numero("ID traslado"),numero("ID productor"),texto("Código del residuo"),numero("ID destino"),decimal("Cantidad a trasladar (kg)"),fecha("Fecha de salida"));
            case 9 -> gestion.agregarParticipacion(numero("ID traslado"),numero("ID transportista"),texto("Medio (terrestre, marítimo, etc.)"),texto("Vehículo"),decimal("Kilómetros"),decimal("Costo"));
            case 10 -> gestion.registrarLlegada(numero("ID traslado"),fecha("Fecha de llegada"));
            case 11 -> gestion.agregarTratamiento(numero("ID tratamiento"),numero("ID traslado entregado"),texto("Tipo"),texto("Descripción"),fecha("Fecha de tratamiento"));
            default -> {System.out.println("Opción no reconocida.");return;}
        }
        System.out.println("Registro realizado.");
    }
    private void consultas(){
        System.out.println("\n1 Productores  2 Constituyentes  3 Envases  4 Residuos");
        System.out.println("5 Destinos  6 Transportistas  7 Traslados  8 Tratamientos");
        System.out.println("9 Residuo por productor y código  10 Detalle de traslado  11 Informe");
        switch(numero("Qué deseas consultar")){
            case 1 -> mostrar("Productores",gestion.productores());
            case 2 -> mostrar("Constituyentes",gestion.constituyentes());
            case 3 -> mostrar("Envases",gestion.envases());
            case 4 -> mostrar("Residuos",gestion.residuos());
            case 5 -> mostrar("Destinos",gestion.destinos());
            case 6 -> mostrar("Transportistas",gestion.transportistas());
            case 7 -> mostrar("Traslados",gestion.traslados());
            case 8 -> mostrar("Tratamientos",gestion.tratamientos());
            case 9 -> {
                Residuo r=gestion.residuo(numero("ID productor"),texto("Código del residuo"));
                System.out.println(r);mostrar("Composición química",r.getComposicion());
                System.out.println("Cantidad sin trasladar: "+gestion.disponible(r)+" kg");
            }
            case 10 -> {
                Traslado t=gestion.traslado(numero("ID traslado"));
                System.out.println(t);mostrar("Transportistas y trayectos",t.getParticipaciones());
            }
            case 11 -> System.out.println(gestion.informe());
            default -> System.out.println("Opción no reconocida.");
        }
    }
    public void iniciar(){
        System.out.println("Sistema de gestión de residuos - Ejercicio 20");
        while(true){
            try{
                System.out.println("\n1. Registrar datos  2. Consultar datos  0. Salir");
                int opcion=numero("Opción");
                if(opcion==0){System.out.println("Hasta luego.");return;}
                if(opcion==1)registros();else if(opcion==2)consultas();else System.out.println("Opción incorrecta.");
            }catch(IllegalArgumentException | IllegalStateException ex){System.out.println("Aviso: "+ex.getMessage());}
        }
    }
}
