package pe.edu.uls.appecho.dto;
import java.util.List;

public record InspeccionRequest(
    String responsable,
    String fechaInspeccion,
    String observacionGeneral,
    List<ItemInspeccion> items
) {
}
