/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.prueba7.prueba7.controller;

import com.prueba7.prueba7.model.Aprendiz;
import com.prueba7.prueba7.service.AprendizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/aprendices")
public class AprendizController {

    @Autowired
    private AprendizService service;

    // CREAR
    @PostMapping
    public Aprendiz newAprendiz(@RequestBody Aprendiz aprendiz) {
        return service.newAprendiz(aprendiz);
    }

    // LISTAR TODOS
    @GetMapping
    public Iterable<Aprendiz> getAll() {
        return service.getAll();
    }

    // ACTUALIZAR
    @PutMapping
    public Aprendiz updateAprendiz(@RequestBody Aprendiz aprendiz) {
        return service.modifyAprendiz(aprendiz);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public boolean deleteAprendiz(@PathVariable Long id) {
        return service.deleteAprendiz(id);
    }
}