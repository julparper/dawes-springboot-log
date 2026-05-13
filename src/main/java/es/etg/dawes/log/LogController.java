package es.etg.dawes.log;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController

//Vamos a gestionar el Log usando Lombok, para ello necesitamos la siguiente anotación: @Slf4j 
// es como si hubieses agregado: 
// private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(LogController.class);
//Con esta anotación podemos acceder directamente a la variable log qu escribe en el log 
// y evitamos tener que escribir el código de arriba.
@Slf4j 
public class LogController {
    
    @GetMapping("/sumar")
    public int sumar(@RequestParam int a, @RequestParam int b){

        log.info("Se llama al método sumar con {} + {} ", a, b); //Observa qeu se usa {} como %s en String.Format

        int resultado = a + b;
        log.debug("El resultado de sumar {} + {} es {}", a, b,resultado); //Traza solo para desarrollo "debug"


        return resultado;

    }
}
