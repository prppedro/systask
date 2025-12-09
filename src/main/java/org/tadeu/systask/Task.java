package org.tadeu.systask;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id; 
    private String title; 
    private String subTitle; 
    private Date dueDate; 
    private String description; 
    // 0 = Por fazer
    // 1 = Em progresso
    // 2 = Cancelada
    // 3 = Finalizada
    private Integer status; 

    public Task(String title, String desc)
    {
        this.title       = title; 
        this.description = desc; 
        this.status      = 0; 
    }

    private Boolean behindDueDate ()
    {
        // TODO: Implantar! 
        return false; 
    }
}
