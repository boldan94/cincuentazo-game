package com.bold.cincuentazo.controllers;

public class TaskController{

    public void startTask(Runnable task, Integer delay){
        Thread t = new Thread(()->{
            try {
                Thread.sleep(delay);
                task.run();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        t.setDaemon(true); // evito que quede vivo el hilo al cerrar
        t.start(); // inicio tarea
    }
}
