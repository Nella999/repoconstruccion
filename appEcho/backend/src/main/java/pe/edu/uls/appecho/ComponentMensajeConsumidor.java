package pe.edu.uls.appecho;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import pe.edu.uls.appecho.dto.InspeccionRequest;
import pe.edu.uls.appecho.dto.ItemInspeccion;
import tools.jackson.databind.ObjectMapper;

@Component
public class ComponentMensajeConsumidor {

    private final ObjectMapper objectMapper;

    public ComponentMensajeConsumidor(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @JmsListener(destination = "cola.inspeccion.floral")
    public void recibirMensaje(String mensaje) {
        System.out.println("\n================================");
        System.out.println(" MENSAJE RECIBIDO DESDE MQ");
        System.out.println("================================");
        System.out.println("JSON recibido: " + mensaje);

        InspeccionRequest inspeccion =
                objectMapper.readValue(mensaje, InspeccionRequest.class);

        System.out.println("\nDATOS GENERALES");
        System.out.println("Responsable: " + inspeccion.responsable());
        System.out.println("Fecha: " + inspeccion.fechaInspeccion());
        System.out.println("Observacion: " + inspeccion.observacionGeneral());

        System.out.println("\nFLORES INSPECCIONADAS:");
        for (ItemInspeccion item : inspeccion.items()) {
            System.out.println("----------------------------");
            System.out.println("Nombre: " + item.nombreFlor());
            System.out.println("Estado: " + item.estadoConservacion());
            System.out.println("¿Pedir mas flores?: " + item.pedirMasFlores());
        }

        System.out.println("\nREPORTE FLORAL PROCESADO CORRECTAMENTE");
        System.out.println("================================\n");
    }
}
