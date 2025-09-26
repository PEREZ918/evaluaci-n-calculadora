package com.proyecto.calculadora;

import org.springframework.web.bind.annotation.*;
import operaciones.suma;
import operaciones.resta;
import operaciones.multiplicacion;


@RestController
@RequestMapping("/api/calculadora")
public class CalculadoraController {

    @GetMapping("/sumar")
    public double sumar(@RequestParam double num1, @RequestParam double num2){
        double sumar = new suma().sumar(num1, num2);
        return num1 + num2;
    }

    @GetMapping("/restar")
    public double restar(@RequestParam double num1, @RequestParam double num2){
        double resta = new resta().restar(num1, num2);
        return num1 - num2;
    }

    @GetMapping("/multiplicar")
    public double multiplicar(@RequestParam double num1, @RequestParam double num2){
        double result = new multiplicacion().multiplicar(num1, num2);
        return num1 * num2;
    }

    
}
