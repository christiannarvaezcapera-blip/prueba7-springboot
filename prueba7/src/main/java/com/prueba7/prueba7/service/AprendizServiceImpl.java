/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.prueba7.prueba7.service;

import com.prueba7.prueba7.model.Aprendiz;
import com.prueba7.prueba7.repositorio.AprendizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AprendizServiceImpl implements AprendizService {

    @Autowired
    private AprendizRepository repository;

    @Override
    public Aprendiz newAprendiz(Aprendiz aprendiz) {
        return repository.save(aprendiz);
    }

    @Override
    public Iterable<Aprendiz> getAll() {
        return repository.findAll();
    }

    @Override
    public Aprendiz modifyAprendiz(Aprendiz aprendiz) {
        return repository.save(aprendiz);
    }

    @Override
    public boolean deleteAprendiz(Long id) {
        try {
            repository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}