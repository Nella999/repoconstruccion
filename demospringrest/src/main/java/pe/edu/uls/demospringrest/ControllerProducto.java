package pe.edu.uls.demospringrest;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@SuppressWarnings("unused")
@RestController
public class ControllerProducto {
    //cambiar a PathVariable y ponerle un name 
    @GetMapping("/producto/{id}")
    public Producto consultarProducto(@PathVariable(name= "id") int id) {
        Producto p = new Producto(id, "Producto"+id, 2*id);
        return p;
    }
    
    //Request body convierte json a java
    //jason es trilingue, entiende de todo
    @PostMapping("/producto/nuevo")
    public Producto registrarProducto(@RequestBody Producto nuevo) {
        Date ahora = new Date();
        nuevo.setId((int)ahora.getTime()); 
        return nuevo;
    }
    
}
