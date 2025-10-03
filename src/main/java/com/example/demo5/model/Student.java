package com.example.demo5.model;

import javax.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private double theory;
    private double practice;
    private String describes;
    private String evaluate;

    @ManyToOne
    @JoinColumn(name = "class_id", nullable = false)
    private Clazz aClass;

    public Student() {
    }

    public Student(int id, String name, double theory, double practice, String describes, String evaluate, Clazz aClass) {
        this.id = id;
        this.name = name;
        this.theory = theory;
        this.practice = practice;
        this.describes = describes;
        this.evaluate = evaluate;
        this.aClass = aClass;
    }

    // Getters và Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getTheory() { return theory; }
    public void setTheory(double theory) { this.theory = theory; }

    public double getPractice() { return practice; }
    public void setPractice(double practice) { this.practice = practice; }

    public String getDescribes() { return describes; }
    public void setDescribes(String describes) { this.describes = describes; }

    public String getEvaluate() { return evaluate; }
    public void setEvaluate(String evaluate) { this.evaluate = evaluate; }

    public Clazz getaClass() { return aClass; }
    public void setaClass(Clazz aClass) { this.aClass = aClass; }
}
