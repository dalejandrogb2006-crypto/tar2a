package com.example.ejerciomvc.controlador;

import com.example.ejerciomvc.modelo.Tarea; // Asegúrate de que esta ruta coincida con tu carpeta modelo
import com.example.ejerciomvc.TareaRepositorio;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TareaControlador {

    private final TareaRepositorio repositorio;

    public TareaControlador(TareaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    // 1. Leer: Muestra la lista de tareas al cargar la página
    @GetMapping("/")
    public String listarTareas(Model model) {
        model.addAttribute("tareas", repositorio.findAll());
        return "index";
    }

    // 2. Crear: Recibe el texto del formulario y lo guarda en la base de datos
    @PostMapping("/guardar")
    public String guardarTarea(@RequestParam String descripcion) {
        Tarea nuevaTarea = new Tarea();
        nuevaTarea.setDescripcion(descripcion);
        repositorio.save(nuevaTarea); // Guarda en Postgres (Docker)
        return "redirect:/"; // Recarga la página para ver el cambio
    }
}