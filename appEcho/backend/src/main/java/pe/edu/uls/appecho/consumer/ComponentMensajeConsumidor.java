package pe.edu.uls.appecho.consumer;
import pe.edu.uls.appecho.dto.InspeccionRequest;
import pe.edu.uls.appecho.dto.ItemInspeccion;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import tools.jackson.databind.ObjectMapper;

@Component
public class ComponentMensajeConsumidor {

    @Autowired
    private ObjectMapper objectMapper;

    @JmsListener(
        destination = "cola.inspeccion.floral"
    )
    public void recibirMensaje(String mensaje)
            throws Exception {

        System.out.println("\n================================");
        System.out.println(" MENSAJE RECIBIDO DESDE MQ");
        System.out.println("================================");

        // Mostrar el JSON recibido
        System.out.println("JSON recibido: " + mensaje);

        // Convertir JSON a objeto Java
        InspeccionRequest inspeccion =
                objectMapper.readValue(
                    mensaje,
                    InspeccionRequest.class
                );

        System.out.println("\nDATOS GENERALES");

        System.out.println(
            "Responsable: " + inspeccion.responsable()
        );

        System.out.println(
            "Fecha: " + inspeccion.fechaInspeccion()
        );

        System.out.println(
            "Observacion: " + inspeccion.observacionGeneral()
        );

        System.out.println("\nFLORES INSPECCIONADAS:");

        for (ItemInspeccion item : inspeccion.items()) {

            System.out.println("----------------------------");

            System.out.println(
                "Nombre: " + item.nombreFlor()
            );

            System.out.println(
                "¿Pedir más flores?: " + item.pedirMasFlores()
            );

            System.out.println(
                "Estado: " + item.estadoConservacion()
            );
        }

        System.out.println("\nREPORTE PROCESADO CORRECTAMENTE");
        System.out.println("================================\n");
    }
}
