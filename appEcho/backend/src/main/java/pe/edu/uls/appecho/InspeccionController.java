package pe.edu.uls.appecho;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import pe.edu.uls.appecho.dto.InspeccionRequest;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api/inspecciones")
@CrossOrigin(origins = {
    "http://localhost:4200",
    "http://127.0.0.1:4200"
})
public class InspeccionController {

    private static final String COLA = "cola.inspeccion.floral";

    private final JmsTemplate jmsTemplate;
    private final ObjectMapper objectMapper;

    public InspeccionController(
            JmsTemplate jmsTemplate,
            ObjectMapper objectMapper) {
        this.jmsTemplate = jmsTemplate;
        this.objectMapper = objectMapper;
    }

    @PostMapping("/enviar")
    public Map<String, Object> enviarInspeccion(
            @RequestBody InspeccionRequest inspeccion) {

        if (inspeccion == null
                || inspeccion.items() == null
                || inspeccion.items().size() < 3) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El reporte debe contener al menos tres flores"
            );
        }

        String json = objectMapper.writeValueAsString(inspeccion);

        // Mismo mecanismo que repomom: convertir a JSON y enviar con JmsTemplate.
        jmsTemplate.convertAndSend(COLA, json);

        System.out.println(">>> Mensaje de inspeccion floral enviado correctamente a MQ");

        return Map.of(
            "mensaje", "Reporte floral enviado correctamente a MQ",
            "cola", COLA,
            "datos", inspeccion
        );
    }
}
