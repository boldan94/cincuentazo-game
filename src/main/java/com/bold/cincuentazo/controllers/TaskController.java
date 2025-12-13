package com.bold.cincuentazo.controllers;

import com.bold.cincuentazo.exceptions.InvalidTaskConfigException;

public class TaskController{

    public void startTask(Runnable task, Integer delay){
        if (task == null) {
            throw new InvalidTaskConfigException("La tarea no puede ser null");
        }
        if (delay == null || delay < 0) {
            throw new InvalidTaskConfigException("El delay debe ser un entero no negativo");
        }
        Thread t = new Thread(()->{
            try {
                Thread.sleep(delay);
                task.run();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        t.setDaemon(true); // evito que quede vivo el hilo al cerrar
        t.start(); // inicio tarea
    }
}
