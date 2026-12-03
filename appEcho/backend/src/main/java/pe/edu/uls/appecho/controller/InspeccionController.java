
package pe.edu.uls.appecho.controller;

import java.util.Map;

import pe.edu.uls.appecho.dto.InspeccionRequest;
import pe.edu.uls.appecho.config.ArtemisConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.*;

import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api/inspecciones")
@CrossOrigin(origins = {
    "http://localhost:4200",
    "http://127.0.0.1:4200"
})
public class InspeccionController {

    private static final String COLA =
            "cola.inspeccion.floral";

    @Autowired
    private JmsTemplate jmsTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @PostMapping("/enviar")
    public Map<String, Object> enviarInspeccion(
            @RequestBody InspeccionRequest inspeccion)
            throws Exception {

        // Validar que existan al menos tres items
        if (inspeccion == null
                || inspeccion.items() == null
                || inspeccion.items().size() < 3) {

            throw new IllegalArgumentException(
                "El reporte debe contener al menos tres flores"
            );
        }

        // Convertir el objeto a JSON
        String json = objectMapper.writeValueAsString(
                inspeccion
        );

        // Enviar el mensaje a la cola MQ
        jmsTemplate.convertAndSend(COLA, json);

        System.out.println(
            ">>> MENSAJE ENVIADO CORRECTAMENTE A MQ"
        );

        return Map.of(
            "mensaje", "Reporte enviado correctamente a MQ",
            "cola", COLA,
            "datos", inspeccion
        );
    }
}
