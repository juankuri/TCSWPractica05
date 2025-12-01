package org.uv.TCSWPractica05;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestController
@RequestMapping("/empleados")
public class ControllerEmpleados {

    @Autowired
    private RepositoryEmpleados RepositoryEmpleados;

    @GetMapping()
    public List<Empleados> list() {
        return RepositoryEmpleados.findAll();
    }

    @GetMapping("/{id}")
    public Empleados get(@PathVariable Long id) {
        Optional<Empleados> optionalEmpleado = RepositoryEmpleados.findById(id);
        if (!optionalEmpleado.isEmpty()) {
            return optionalEmpleado.get();
        } else {
            return null;
        }
    }

//    @PutMapping("/{id}")
//    public ResponseEntity<?> put(@PathVariable String id, @RequestBody Object input) {
//        return null;
//    }
    @PostMapping
    public ResponseEntity<Empleados> post(@RequestBody Empleados emp) {
        Empleados empNew = RepositoryEmpleados.save(emp);
        return ResponseEntity.ok(empNew);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Empleados> delete(@PathVariable Long id) {
        Optional<Empleados> optEmpleado = RepositoryEmpleados.findById(id);
        if (optEmpleado.isPresent()) {
            RepositoryEmpleados.delete(optEmpleado.get());
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Empleados> put(@RequestBody Empleados emp, @PathVariable Long id) {
        Optional<Empleados> optEmpleado = RepositoryEmpleados.findById(id);

        if (optEmpleado.isPresent()) {
            Empleados empleado = optEmpleado.get();
            empleado.setNombre(emp.getNombre());
            empleado.setDireccion(emp.getDireccion());
            empleado.setTelefono(emp.getTelefono());

            RepositoryEmpleados.save(empleado);
            return ResponseEntity.ok(empleado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR, reason = "Error message")
    public void handleError() {
    }

}
