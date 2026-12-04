package com.gimnasio.gimnasiomarcosweb.controller;

import com.gimnasio.gimnasiomarcosweb.model.Cliente;
import com.gimnasio.gimnasiomarcosweb.repository.ClienteRepository;
import com.gimnasio.gimnasiomarcosweb.repository.EntrenadorRepository;
import com.gimnasio.gimnasiomarcosweb.repository.MembresiaRepository;
import com.gimnasio.gimnasiomarcosweb.repository.ReservaRepository;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500"})
@RequestMapping("/api/gym")
public class GymFitApiController {
    private final ClienteRepository clientes;
    private final MembresiaRepository membresias;
    private final EntrenadorRepository entrenadores;
    private final ReservaRepository reservas;

    public GymFitApiController(ClienteRepository clientes, MembresiaRepository membresias,
            EntrenadorRepository entrenadores, ReservaRepository reservas) {
        this.clientes = clientes; this.membresias = membresias;
        this.entrenadores = entrenadores; this.reservas = reservas;
    }

    @GetMapping("/resumen")
    public Map<String, Long> resumen() {
        return Map.of("clientes", clientes.count(), "membresias", membresias.count(),
                "entrenadores", entrenadores.count(), "reservas", reservas.count());
    }

    @GetMapping("/clientes")
    public Object listarClientes() { return clientes.findAll(); }

    @GetMapping("/clientes/{id}")
    public Cliente buscarCliente(@PathVariable Integer id) {
        return clientes.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/clientes")
    @ResponseStatus(HttpStatus.CREATED)
    public Cliente crearCliente(@RequestBody Cliente cliente) {
        cliente.setId(0);
        return clientes.save(cliente);
    }

    @PutMapping("/clientes/{id}")
    public Cliente actualizarCliente(@PathVariable Integer id, @RequestBody Cliente datos) {
        Cliente c = buscarCliente(id);
        c.setNombre(datos.getNombre()); c.setApellido(datos.getApellido());
        c.setDni(datos.getDni()); c.setTelefono(datos.getTelefono()); c.setCorreo(datos.getCorreo());
        return clientes.save(c);
    }

    @DeleteMapping("/clientes/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarCliente(@PathVariable Integer id) { clientes.delete(buscarCliente(id)); }
}
