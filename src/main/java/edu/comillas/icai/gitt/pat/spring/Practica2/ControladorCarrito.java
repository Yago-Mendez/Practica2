package edu.comillas.icai.gitt.pat.spring.Practica2;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
public class ControladorCarrito {

    private final Map<Long, ModeloCarrito> carritos = new ConcurrentHashMap<>();

    //1. Create
    @PostMapping("/api/carrito")
    @ResponseStatus(HttpStatus.CREATED)

    public ModeloCarrito crea(@RequestBody ModeloCarrito carritoNuevo) {
        carritos.put(carritoNuevo.idCarrito(), carritoNuevo);
        return carritoNuevo;
    }

    //2. Read
    @GetMapping("/api/carrito/{idCarrito}")
    public ModeloCarrito buscar(@PathVariable Long idCarrito) {
        if (carritos.get(idCarrito) == null) {
            //Si no existe
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Carrito no encontrado");

        }
        return carritos.get(idCarrito);
    }

    //3. Update
    @PutMapping("/api/carrito/{idCarrito}")
    public ModeloCarrito actualizar(@PathVariable Long idCarrito, @RequestBody ModeloCarrito carritoActualizado){
        if(!carritos.containsKey(idCarrito)){
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Carrito no encontrado para actualizar");
        }
        carritos.put(idCarrito, carritoActualizado);
        return carritoActualizado;
    }

    //4. Delete
    @DeleteMapping("/api/carrito/{idCarrito}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar(@PathVariable Long idCarrito) {
        if (carritos.remove(idCarrito) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Carrito no encontrado para borrar");
        }
    }
}
