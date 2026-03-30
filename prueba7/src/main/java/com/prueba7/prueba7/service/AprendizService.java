/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package com.prueba7.prueba7.service;

import com.prueba7.prueba7.model.Aprendiz;

public interface AprendizService {

    public Aprendiz newAprendiz(Aprendiz aprendiz);

    public Iterable<Aprendiz> getAll();

    public Aprendiz modifyAprendiz(Aprendiz aprendiz);

    public boolean deleteAprendiz(Long id);
}