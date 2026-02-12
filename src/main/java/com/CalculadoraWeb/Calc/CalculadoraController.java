package com.CalculadoraWeb.Calc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculadoraController {

    @GetMapping("/")
    public String calculadora() {
        return "calculadora";
    }

    @PostMapping("/calcular")
    public String calcular(
            @RequestParam double num1,
            @RequestParam String operator,
            @RequestParam double num2,
            Model model) {
        
        double resultado = 0;
        String mensagem = "Calculadora funcionando!";
        
        try {
            switch (operator) {
                case "+":
                    resultado = num1 + num2;
                    break;
                case "-":
                    resultado = num1 - num2;
                    break;
                case "*":
                    resultado = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        mensagem = "Erro: Divisão por zero!";
                    } else {
                        resultado = num1 / num2;
                    }
                    break;
                case "%":
                    resultado = (num1 / 100) * num2;
                    break;
                default:
                    mensagem = "Operador inválido! Use +, -, *, / ou %";
                    break;
            }
        } catch (Exception e) {
            mensagem = "Erro no cálculo: " + e.getMessage();
        }
        
        model.addAttribute("num1", num1);
        model.addAttribute("operator", operator);
        model.addAttribute("num2", num2);
        model.addAttribute("resultado", resultado);
        model.addAttribute("mensagem", mensagem);
        
        return "calculadora";
    }
}
